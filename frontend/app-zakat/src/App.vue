<script lang="ts">
import { ref } from "vue";
import Navbar from "./components/Navbar.vue";
import Sidebar from "./components/Sidebar.vue";

export default {
  name: "App",
  components: {
    Navbar,
    Sidebar,
  },
  setup() {
    const sidebarOpen = ref(false);

    const toggleSidebar = () => {
      sidebarOpen.value = !sidebarOpen.value;
    };

    return {
      sidebarOpen,
      toggleSidebar,
    };
  }
};
</script>

<template>
  <div class="flex flex-col h-screen">
    <!-- Navbar -->
    <Navbar @toggleSidebar="toggleSidebar" />

    <!-- Content -->
    <div class="flex flex-grow overflow-hidden">
      <!-- Sidebar -->
      <Sidebar :isOpen="sidebarOpen" />

      <!-- Main Content -->
      <main class="flex-1 p-4 overflow-y-auto">
        <router-view />
      </main>
    </div>
  </div>
</template>
