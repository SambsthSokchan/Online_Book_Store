// Main JavaScript for Online Bookstore
document.addEventListener('DOMContentLoaded', () => {
    console.log('Bookstore loaded');

    // Carousel Logic
    const track = document.getElementById('track');
    const nextBtn = document.getElementById('nextBtn');
    const prevBtn = document.getElementById('prevBtn');

    if (track && nextBtn && prevBtn) {
        const cards = track.querySelectorAll('.book-card');
        if (cards.length === 0) return;

        // Calculate card width dynamically (card width + gap)
        const cardWidth = cards[0].getBoundingClientRect().width;
        // Get gap from CSS (computed style)
        const style = window.getComputedStyle(track);
        const gap = parseFloat(style.gap) || 20;
        const slideAmount = cardWidth + gap;

        let currentPosition = 0;

        // Determine how many are visible container / SlideAmount (approx)
        const containerWidth = track.parentElement.getBoundingClientRect().width;
        const visibleItems = Math.floor(containerWidth / cardWidth);
        const maxScroll = (cards.length - visibleItems) * slideAmount;

        // Initial Button States
        updateButtons();

        // Handle Window Resize to Recalculate
        window.addEventListener('resize', () => {
            // Re-fetch logic if needed, simplify for now by resetting
            // Ideally we'd recalculate maxScroll and clamp currentPosition
        });

        nextBtn.addEventListener('click', () => {
            currentPosition += slideAmount;

            // Limit checks
            // For a simple non-infinite carousel
            const realMax = (cards.length * slideAmount) - containerWidth + 20; // +20 buffer

            if (currentPosition > realMax) {
                currentPosition = realMax > 0 ? realMax : 0;
            }

            track.style.transform = `translateX(-${currentPosition}px)`;
            updateButtons();
        });

        prevBtn.addEventListener('click', () => {
            currentPosition -= slideAmount;
            if (currentPosition < 0) {
                currentPosition = 0;
            }
            track.style.transform = `translateX(-${currentPosition}px)`;
            updateButtons();
        });

        function updateButtons() {
            // Optional: Disable buttons if at ends
            // prevBtn.disabled = currentPosition <= 0;
            // ...
        }
    }

    // ============================
    // Sidebar Interactions
    // ============================

    // ============================
    // Navbar Interactions (Moved Up for Safety)
    // ============================
    const btnMenus = document.getElementById('btnMenus');
    const menusDropdown = document.getElementById('menusDropdown');
    const btnUser = document.getElementById('btnUser');
    const userDropdown = document.getElementById('userDropdown');

    // Toggle Menus
    // Toggle Menus
    if (btnMenus && menusDropdown) {
        btnMenus.addEventListener('click', (e) => {
            e.stopPropagation();
            // Toggle active class
            menusDropdown.classList.toggle('active');
            btnMenus.classList.toggle('active');

            // Close other
            if (userDropdown) {
                userDropdown.classList.remove('active');
                if (btnUser) btnUser.classList.remove('active'); // Assuming btnUser might have active state logic later
            }
        });

        // Close on outside click
        document.addEventListener('click', (e) => {
            if (!menusDropdown.contains(e.target) && !btnMenus.contains(e.target)) {
                menusDropdown.classList.remove('active');
                btnMenus.classList.remove('active');
            }
        });
    }

    // Toggle User Profile
    if (btnUser && userDropdown) {
        btnUser.addEventListener('click', (e) => {
            e.stopPropagation();
            userDropdown.classList.toggle('active');

            // Close other
            if (menusDropdown) {
                menusDropdown.classList.remove('active');
                if (btnMenus) btnMenus.classList.remove('active');
            }
        });

        document.addEventListener('click', (e) => {
            if (!userDropdown.contains(e.target) && !btnUser.contains(e.target)) {
                userDropdown.classList.remove('active');
            }
        });
    }

    // ============================
    // Sidebar Interactions
    // ============================

    // Collapsible Filters
    // Only run if elements exist
    const filterHeaders = document.querySelectorAll('.filter-header');
    if (filterHeaders.length > 0) {
        filterHeaders.forEach(header => {
            header.addEventListener('click', () => {
                const icon = header.querySelector('i');
                const content = header.nextElementSibling;

                if (content) {
                    if (content.style.display === 'none') {
                        content.style.display = 'block';
                        icon.classList.remove('fa-chevron-down');
                        icon.classList.add('fa-chevron-up');
                    } else {
                        content.style.display = 'none';
                        icon.classList.remove('fa-chevron-up');
                        icon.classList.add('fa-chevron-down');
                    }
                }
            });
        });
    }

    // Price Slider Logic
    const slider1 = document.getElementById("slider-1");
    const slider2 = document.getElementById("slider-2");
    const range1 = document.getElementById("range1");
    const range2 = document.getElementById("range2");
    const sliderTrack = document.querySelector(".slider-track");
    // Safer max value retrieval
    const sliderMaxValue = (slider1 && slider1.max) ? parseInt(slider1.max) : 100;

    if (slider1 && slider2 && range1 && range2 && sliderTrack) {

        // Initialize sliders from inputs (server values)
        slider1.value = range1.value || 0;
        slider2.value = range2.value || sliderMaxValue;

        // Initial Fill
        fillColor();

        window.slideOne = function () {
            let val1 = parseInt(slider1.value);
            let val2 = parseInt(slider2.value);
            if (val2 - val1 <= 0) {
                slider1.value = val2;
            }
            range1.value = slider1.value;
            fillColor();
        }

        window.slideTwo = function () {
            let val1 = parseInt(slider1.value);
            let val2 = parseInt(slider2.value);
            if (val2 - val1 <= 0) {
                slider2.value = val1;
            }
            range2.value = slider2.value;
            fillColor();
        }

        function fillColor() {
            let val1 = parseInt(slider1.value);
            let val2 = parseInt(slider2.value);
            let percent1 = (val1 / sliderMaxValue) * 100;
            let percent2 = (val2 / sliderMaxValue) * 100;
            sliderTrack.style.background = `linear-gradient(to right, #dadae5 ${percent1}%, #6C5DD3 ${percent1}%, #6C5DD3 ${percent2}%, #dadae5 ${percent2}%)`;
        }

        // Input Box Listeners
        range1.addEventListener('input', function () {
            let val = parseInt(this.value) || 0;
            let currentMax = parseInt(slider2.value);

            // Validate against Max
            if (val > currentMax) {
                val = currentMax;
                // Optional: Update input value visually to show clamp? 
                // this.value = val; // Uncomment to force input text update immediately
            }

            slider1.value = val;
            fillColor();
        });

        range2.addEventListener('input', function () {
            let val = parseInt(this.value) || sliderMaxValue;
            let currentMin = parseInt(slider1.value);

            // Validate against Min
            if (val < currentMin) {
                val = currentMin;
            }

            slider2.value = val;
            fillColor();
        });
    }


    // ============================
    // Dynamic Menus Logic
    // ============================
    (function () {
        function loadCategories() {
            const menusList = document.getElementById('menusList');
            if (menusList) {
                fetch('/api/categories')
                    .then(response => {
                        if (!response.ok) throw new Error('Network response was not ok');
                        return response.json();
                    })
                    .then(categories => {
                        const fragment = document.createDocumentFragment();
                        categories.forEach(cat => {
                            const li = document.createElement('li');
                            const a = document.createElement('a');
                            a.href = `/books?categoryIds=${cat.id}`;
                            a.textContent = cat.name;
                            li.appendChild(a);
                            fragment.appendChild(li);
                        });

                        // Insert before the last item (Browse All)
                        if (menusList.lastElementChild) {
                            menusList.insertBefore(fragment, menusList.lastElementChild);
                        } else {
                            menusList.appendChild(fragment);
                        }
                    })
                    .catch(err => console.error('Failed to load categories:', err));
            }
        }

        if (document.readyState === 'loading') {
            document.addEventListener('DOMContentLoaded', loadCategories);
        } else {
            loadCategories();
        }
    })();

    // ============================
    // Sort Menu Logic
    // ============================
    window.toggleSortMenu = function () {
        const menu = document.getElementById('sortMenu');
        if (menu) {
            menu.classList.toggle('active');
        }
    }

    window.applySort = function (sortValue) {
        const sortInput = document.getElementById('sortInput');
        const form = document.getElementById('filterForm');
        if (sortInput && form) {
            sortInput.value = sortValue;
            form.submit();
        }
    }

    // Close sort menu on outside click
    document.addEventListener('click', (e) => {
        const sortDropdown = document.querySelector('.sort-dropdown');
        const sortMenu = document.getElementById('sortMenu');
        if (sortDropdown && sortMenu && !sortDropdown.contains(e.target)) {
            sortMenu.classList.remove('active');
        }
    });



    // ============================
    // View Switching Logic
    // ============================
    const btnViewList = document.getElementById('btnViewList');
    const btnViewGrid = document.getElementById('btnViewGrid');
    const bookGrid = document.querySelector('.book-grid-modern');

    if (btnViewList && btnViewGrid && bookGrid) {
        btnViewList.addEventListener('click', () => {
            bookGrid.classList.add('list-view');
            btnViewList.classList.add('active');
            btnViewGrid.classList.remove('active');
        });

        btnViewGrid.addEventListener('click', () => {
            bookGrid.classList.remove('list-view');
            btnViewGrid.classList.add('active');
            btnViewList.classList.remove('active');
        });
    }

});
