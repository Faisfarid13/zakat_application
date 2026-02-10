<template>
  <div class="w-full bg-[#fefefe] shadow-md shadow-gray-100">
    <nav class="text-white p-4">
      <div class="container mx-auto flex justify-between items-center">
        <div class="flex items-center space-x-4">
          <!-- Hamburger Button for Mobile -->
          <button 
            @click="$emit('toggleSidebar')" 
            class="text-black md:hidden focus:outline-none"
          >
            <!-- Simple Hamburger Icon -->
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"
              xmlns="http://www.w3.org/2000/svg">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                d="M4 6h16M4 12h16M4 18h16">
              </path>
            </svg>
          </button>

          <router-link to="/">
            <h1 class="text-2xl font-semibold text-black cursor-pointer">
              Ramadhan 1445H
            </h1>
          </router-link>
        </div>

        <div class="flex items-center">
          <router-link to="/inputZakat">
            <h3 class="text-lg font-semibold mr-4 text-black cursor-pointer">
              UPZ NURUL ILMI
            </h3>
          </router-link>
        </div>
      </div>
    </nav>
  </div>
</template>

<script lang="ts">
export default {
  name: "Navbar",
  emits: ['toggleSidebar'], // Emit event untuk buka tutup sidebar
};
</script>

<style scoped>
/* Optional Scoped CSS */
</style>
