<template>
  <div
    :class="[
      'fixed inset-y-0 left-0 z-30 w-64 bg-[#fefefe] shadow-md shadow-gray-100 transform transition-transform duration-300 ease-in-out',
      isOpen ? 'translate-x-0' : '-translate-x-full',
      'md:relative md:translate-x-0 md:w-[15%] md:h-auto'
    ]"
  >
    <aside class="p-3">
      <div class="p-3">
        <h3 class="text-2xl font-semibold mb-6">Menu</h3>
        <nav>
          <ul class="space-y-4">
            <router-link to="/inputZakat" custom v-slot="{ navigate, isActive }">
              <li
                @click="navigate"
                :class="[
                  'w-full p-3 rounded cursor-pointer flex items-center space-x-2',
                  isActive
                    ? 'bg-green-800 text-white font-bold shadow-xl'
                    : 'hover:bg-green-800 hover:font-bold hover:text-white hover:shadow-xl'
                ]"
              >
                <FontAwesomeIcon :icon="faSquarePlus" />
                <span>Input Zakat</span>
              </li>
            </router-link>
            <router-link to="/listZakat" custom v-slot="{ navigate, isActive }">
              <li
                @click="navigate"
                :class="[
                  'w-full p-3 rounded cursor-pointer flex items-center space-x-2',
                  isActive
                    ? 'bg-green-800 text-white font-bold shadow-xl'
                    : 'hover:bg-green-800 hover:font-bold hover:text-white hover:shadow-xl'
                ]"
              >
                <FontAwesomeIcon :icon="faList" />
                <span>List Zakat</span>
              </li>
            </router-link>
            <router-link to="/dataZakat" custom v-slot="{ navigate, isActive }">
              <li
                @click="navigate"
                :class="[
                  'w-full p-3 rounded cursor-pointer flex items-center space-x-2',
                  isActive
                    ? 'bg-green-800 text-white font-bold shadow-xl'
                    : 'hover:bg-green-800 hover:font-bold hover:text-white hover:shadow-xl'
                ]"
              >
                <FontAwesomeIcon :icon="faChartSimple" />
                <span>Data Zakat</span>
              </li>
            </router-link>
          </ul>
        </nav>
      </div>
    </aside>
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import type { PropType } from "vue";
import { FontAwesomeIcon } from "@fortawesome/vue-fontawesome";
import { faList, faSquarePlus, faChartSimple } from "@fortawesome/free-solid-svg-icons";

export default defineComponent({
  name: "Sidebar",
  components: { FontAwesomeIcon },
  props: {
    isOpen: {
      type: Boolean as PropType<boolean>,
      required: true,
    },
  },
  data() {
    return {
      faList,
      faSquarePlus,
      faChartSimple
    };
  },
});
</script>
