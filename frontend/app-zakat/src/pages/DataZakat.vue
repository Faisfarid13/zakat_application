<template>
    <div>
      <h2 class="text-2xl font-semibold text-left mb-5">Data Zakat</h2>
      <div class="bg-[#fefefe] min-h-screen p-8 space-y-8">
        
        <!-- Cards -->
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
          <div v-for="item in cards" :key="item.label" class="bg-white shadow-md rounded-lg p-4 flex flex-col items-center space-y-2">
            <div :class="item.iconBackground + ' p-2 rounded-full'">
              <FontAwesomeIcon :icon="item.icon" size="lg" />
            </div>
            <div class="text-gray-600 font-medium text-xs">{{ item.label }}</div>
            <div class="text-xl font-bold">{{ item.value }}</div>
          </div>
        </div>
  
        <!-- Rincian -->
        <h3 class="text-lg font-bold mb-4">Rincian Total</h3>
          <div class="text-sm text-gray-700">Total Zakat Fitrah (Uang): <strong>Rp.{{ formatCurrency(dataZakat?.totalZakatFitrahUang) }}</strong></div>
          <div class="text-sm text-gray-700">Total Zakat Fitrah (Beras dikonversi Uang): 
            <strong>Rp.{{ formatCurrency(totalBerasToUang) }}</strong>
          </div>
          <div class="text-sm text-gray-700">Total Zakat Fitrah (Keseluruhan): 
            <strong>Rp.{{ formatCurrency(totalKeseluruhan) }}</strong>
          </div>
          <div class="text-sm text-gray-700">Bagian Amil (12.5%): 
            <strong>Rp.{{ formatCurrency(bagianAmil) }}</strong>
          </div>
          <div class="text-sm text-gray-700">Bagian Mustahik: 
            <strong>Rp.{{ formatCurrency(bagianMustahik) }}</strong>
          </div>
  
        <!-- Error Message -->
        <div v-if="error" class="text-center text-red-500 mt-6">{{ error }}</div>
  
      </div>
    </div>
  </template>
  
  <script lang="ts">
  import { defineComponent, onMounted, ref, computed } from 'vue';
  import Api from "../api";
  import { FontAwesomeIcon } from "@fortawesome/vue-fontawesome";
  import { faUsers, faBox } from "@fortawesome/free-solid-svg-icons";
  
  export default defineComponent({
    name: "DataZakat",
    components: { FontAwesomeIcon },
    setup() {
      const loading = ref(false);
      const error = ref<string | null>(null);
  
      const dataZakat = ref<{
        totalMuzakki: number,
        totalInfaq: number,
        totalZakatHarta: number,
        totalZakatFitrahUang: number,
        totalZakatFitrahBeras: number
      } | null>(null);
  
      const fetchData = async () => {
        loading.value = true;
        try {
          const response = await Api.get("/muzakki/zakatData");
          dataZakat.value = response.data;
          console.log(dataZakat.value);
        } catch (err) {
          error.value = "Gagal mengambil data";
          console.error(err);
        } finally {
          loading.value = false;
        }
      };
  
      onMounted(() => {
        fetchData();
      });
  
      const totalBerasToUang = computed(() => {
        return (dataZakat.value?.totalZakatFitrahBeras ?? 0) * 15000;
      });
  
      const totalKeseluruhan = computed(() => {
        return (dataZakat.value?.totalZakatFitrahUang ?? 0) + totalBerasToUang.value;
      });
  
      const bagianAmil = computed(() => {
        return totalKeseluruhan.value * 0.125;
      });
  
      const bagianMustahik = computed(() => {
        return totalKeseluruhan.value - bagianAmil.value;
      });
  
      const formatCurrency = (value: number | undefined) => {
        if (value === undefined) return "0";
        return value.toLocaleString('id-ID');
      };
  
      const cards = computed(() => [
        {
          label: "Total Kepala Keluarga",
          value: dataZakat.value?.totalMuzakki ?? '-',
          icon: faUsers,
          iconBackground: 'bg-purple-100 text-purple-600'
        },
        {
          label: "Total Zakat Fitrah",
          value: "Rp." + formatCurrency(dataZakat.value?.totalZakatFitrahUang),
          icon: faBox,
          iconBackground: 'bg-yellow-100 text-yellow-600'
        },
        {
          label: "Total Zakat Harta",
          value: "Rp." + formatCurrency(dataZakat.value?.totalZakatHarta),
          icon: faBox,
          iconBackground: 'bg-yellow-100 text-yellow-600'
        },
        {
          label: "Total Sadaqah",
          value: "Rp." + formatCurrency(dataZakat.value?.totalInfaq),
          icon: faBox,
          iconBackground: 'bg-yellow-100 text-yellow-600'
        },
      ]);
  
      return {
        dataZakat,
        loading,
        error,
        cards,
        totalBerasToUang,
        totalKeseluruhan,
        bagianAmil,
        bagianMustahik,
        formatCurrency
      };
    }
  });
  </script>
  