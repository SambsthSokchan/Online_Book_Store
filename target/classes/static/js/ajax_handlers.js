
document.addEventListener('DOMContentLoaded', function () {
    setupWishlistForms();
    setupCartForms();
});

function setupWishlistForms() {
    const forms = document.querySelectorAll('.wishlist-form');

    forms.forEach(form => {
        // Prevent double binding if function run multiple times
        if (form.dataset.ajaxBound) return;
        form.dataset.ajaxBound = true;

        form.addEventListener('submit', function (e) {
            e.preventDefault();

            const bookId = this.querySelector('input[name="bookId"]').value;
            const button = this.querySelector('button');
            const icon = button.querySelector('i');

            const formData = new FormData();
            formData.append('bookId', bookId);

            headers: {
                // CSRF handled by ignoringRequestMatchers in SecurityConfig
            },
            body: formData
        })
            .then(response => {
                if (response.redirected) {
                    window.location.href = response.url;
                    return;
                }
                if (!response.ok) {
                    return response.text().then(text => { throw new Error(`Status ${response.status}: ${text}`) });
                }
                console.log('Response URL:', response.url);
                return response.text().then(text => {
                    try {
                        return JSON.parse(text);
                    } catch (e) {
                        throw new Error(`JSON Parse Error: ${e.message}. Content: ${text.substring(0, 200)}...`);
                    }
                });
            })
            .then(data => {
                if (!data) return;
                if (data.success) {
                    // Update Icon
                    if (data.status === 'added') {
                        icon.classList.remove('far');
                        icon.classList.add('fas');
                        icon.style.color = '#FF754C'; // Set orange/red color
                    } else {
                        icon.classList.remove('fas');
                        icon.classList.add('far');
                        icon.style.color = ''; // Reset color
                    }

                    // Show small notification (Toast)
                    showToast(data.status === 'added' ? 'Added to Wishlist' : 'Removed from Wishlist');

                    // Update Wishlist Badge
                    const wishlistBadge = document.querySelector('.nav-icons .fa-heart').parentElement.querySelector('.badge');
                    if (wishlistBadge) {
                        wishlistBadge.innerText = data.wishlistCount;
                        wishlistBadge.style.display = data.wishlistCount > 0 ? 'flex' : 'none';
                    } else if (data.wishlistCount > 0) {
                        const btn = document.querySelector('.nav-icons a[href="/wishlist"]');
                        if (btn) {
                            let newBadge = document.createElement('span');
                            newBadge.className = 'badge';
                            newBadge.innerText = data.wishlistCount;
                            btn.appendChild(newBadge);
                        }
                    }
                }
            })
            .catch(error => console.error('Error:', error));
    });
});
}

function setupCartForms() {
    // Select forms via class for robustness
    const forms = document.querySelectorAll('.cart-form');

    forms.forEach(form => {
        if (form.dataset.ajaxBound) return;
        form.dataset.ajaxBound = true;

        form.addEventListener('submit', function (e) {
            e.preventDefault();

            const bookId = this.querySelector('input[name="bookId"]').value;
            const qtyInput = this.querySelector('input[name="quantity"]'); // Might be select or hidden
            const quantity = qtyInput ? qtyInput.value : 1;

            const formData = new FormData();
            formData.append('bookId', bookId);
            formData.append('quantity', quantity);

            headers: {
                // CSRF handled by SecurityConfig
            },
            body: formData
        })
            .then(response => {
                if (response.redirected) {
                    window.location.href = response.url;
                    return;
                }
                return response.json();
            })
            .then(data => {
                if (!data) return;
                if (data.success) {
                    // Update Cart Badge if it exists
                    const badge = document.querySelector('.icon-btn .badge'); // We need to target specific badge
                    // Or specifically find the cart icon's badge
                    // Assuming .icon-btn with fa-shopping-cart
                    // Let's try to be more specific or update all badges for now?
                    // Better: find the cart link/icon. 

                    // Search for cart icon wrapper
                    const cartBadge = document.querySelector('.nav-icons .fa-shopping-cart').parentElement.querySelector('.badge');
                    if (cartBadge) {
                        cartBadge.innerText = data.cartCount;
                        cartBadge.style.display = 'flex'; // Ensure visible
                    } else {
                        // If badge didn't exist, maybe create it? 
                        // For simplicity, assume it exists or just ignore.
                    }

                    showToast('Added to Cart');
                }
            })
            .catch(error => console.error('Error:', error));
    });
});
}

function showToast(message) {
    // Simple toast implementation
    let toast = document.createElement('div');
    toast.className = 'custom-toast';
    toast.innerText = message;

    // Style it
    Object.assign(toast.style, {
        position: 'fixed',
        bottom: '20px',
        right: '20px',
        backgroundColor: '#333',
        color: 'white',
        padding: '10px 20px',
        borderRadius: '8px',
        zIndex: '9999',
        opacity: '0',
        transition: 'opacity 0.3s'
    });

    document.body.appendChild(toast);

    // Trigger animation
    setTimeout(() => toast.style.opacity = '1', 10);

    // Remove after 3 seconds
    setTimeout(() => {
        toast.style.opacity = '0';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}
