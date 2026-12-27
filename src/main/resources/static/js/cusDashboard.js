<script>
  const navbarCollapse = document.getElementById('navbarText');

  // Create Bootstrap collapse instance
  const bsCollapse = new bootstrap.Collapse(navbarCollapse, {
    toggle: false
  });

  function handleResize() {
    if (window.innerWidth >= 1200) {
      // Desktop → always show sidebar
      bsCollapse.show();
    } else {
      // Mobile → keep it collapsed by default
      bsCollapse.hide();
    }
  }

  // Run on load
  handleResize();

  // Run on resize
  window.addEventListener('resize', handleResize);