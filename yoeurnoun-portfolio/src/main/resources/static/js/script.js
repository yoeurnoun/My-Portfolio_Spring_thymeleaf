
document.addEventListener("DOMContentLoaded", function () {

    const navLinks = document.querySelectorAll(
        ".navbar-collapse .nav-link, .navbar-collapse .btn"
    );

    const navbarMenu = document.getElementById("navbarMenu");

    navLinks.forEach(function (link) {

        link.addEventListener("click", function () {

            if (window.innerWidth < 992 &&
                navbarMenu.classList.contains("show")) {

                bootstrap.Collapse
                    .getOrCreateInstance(navbarMenu)
                    .hide();
            }
        });

    });

});
