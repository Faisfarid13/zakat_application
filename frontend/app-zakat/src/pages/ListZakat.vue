<template>
  <h2 class="text-2xl font-semibold text-left mb-5">List Data Zakat</h2>
  <div class="bg-[#fefefe] p-8 min-h-screen">
    <!-- Search Bar -->
    <div class="mb-4">
      <div class="relative flex justify-center">
        <div class="relative w-3/5">
          <input
            type="text"
            v-model="searchQuery"
            @input="handleSearch"
            placeholder="Cari berdasarkan nama muzakki..."
            class="w-full p-2 pl-10 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
          />
          <div class="absolute inset-y-0 left-3 flex items-center pointer-events-none">
            <svg class="h-5 w-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
          </div>
        </div>
      </div>
    </div>

    <!-- Table list zakat -->
    <div class="overflow-x-auto bg-[#fefefe] rounded-lg shadow">
      <table class="min-w-full divide-y divide-gray-200">
        <thead class="bg-gray-100">
          <tr>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Tgl Terima</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Nama Amil</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Nama Muzakki</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Jumlah Jiwa</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Zakat Fitrah</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Beras (Liter)</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Infaq</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Zakat Harta</th>
            <th scope="col" class="px-6 py-3 text-left text-sm font-bold text-black">Keterangan</th>
          </tr>
        </thead>
        <tbody class="bg-white divide-y divide-gray-200">
          <!-- Skeleton loading jika data sedang dipanggil -->
          <template v-if="loading">
            <tr v-for="i in 5" :key="i" class="animate-pulse">
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-32"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-32"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-32"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-32"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-16"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-24"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-24"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-24"></div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="h-4 bg-gray-300 rounded w-24"></div>
              </td>
            </tr>
          </template>
          <!-- Tampilkan data bila loading selesai -->
          <template v-else>
            <tr
              v-for="item in formattedData"
              :key="item.idZakat"
              @click="openModal(item)"
              class="cursor-pointer hover:bg-gray-100"
            >
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.tglTerima }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.namaAmil }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.namaMuzakki }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.jumlahAnggota }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.zakatFitrahUang }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.zakatFitrahBeras }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.infaq }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.zakatHarta }}</td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-800">{{ item.keterangan }}</td>
            </tr>
          </template>
        </tbody>
      </table>
    </div>

    <!-- Pagination Controls -->
    <div class="flex justify-between items-center mt-4">
      <div class="text-sm text-gray-700">
        Menampilkan {{ (currentPage * pageSize) + 1 }} - {{ Math.min((currentPage + 1) * pageSize, totalElements) }} dari {{ totalElements }} data
      </div>
      <div class="flex space-x-2">
        <button
          @click="goToPage(0)"
          :disabled="currentPage === 0"
          class="px-3 py-1 rounded border"
          :class="currentPage === 0 ? 'bg-gray-100 text-gray-400 cursor-not-allowed' : 'bg-white hover:bg-gray-50'"
        >
          First
        </button>
        <button
          @click="goToPage(currentPage - 1)"
          :disabled="currentPage === 0"
          class="px-3 py-1 rounded border"
          :class="currentPage === 0 ? 'bg-gray-100 text-gray-400 cursor-not-allowed' : 'bg-white hover:bg-gray-50'"
        >
          Previous
        </button>
        <span class="px-3 py-1">
          Halaman {{ currentPage + 1 }} dari {{ totalPages }}
        </span>
        <button
          @click="goToPage(currentPage + 1)"
          :disabled="currentPage === totalPages - 1"
          class="px-3 py-1 rounded border"
          :class="currentPage === totalPages - 1 ? 'bg-gray-100 text-gray-400 cursor-not-allowed' : 'bg-white hover:bg-gray-50'"
        >
          Next
        </button>
        <button
          @click="goToPage(totalPages - 1)"
          :disabled="currentPage === totalPages - 1"
          class="px-3 py-1 rounded border"
          :class="currentPage === totalPages - 1 ? 'bg-gray-100 text-gray-400 cursor-not-allowed' : 'bg-white hover:bg-gray-50'"
        >
          Last
        </button>
      </div>
    </div>

    <!-- Modal Detail -->
    <div
      v-if="isModalOpen"
      class="fixed inset-0 bg-gray-600 bg-opacity-50 flex justify-center items-center"
    >
      <div class="bg-white p-6 rounded-lg shadow-lg w-11/12 max-w-lg">
        <!-- Jika belum dalam mode edit, tampilkan detail -->
        <template v-if="!isEditMode">
          <h2 class="text-2xl font-semibold mb-4 text-center">Rincian Anggota Keluarga</h2>
          <p><strong>Nama Muzakki:</strong> {{ selectedData.namaMuzakki }}</p>
          <p><strong>Alamat:</strong> {{ selectedData.alamat }}</p>
          <table class="min-w-full divide-y divide-gray-200 mt-4 bg-gray-50 rounded-lg shadow">
            <thead>
              <tr>
                <th class="px-4 py-2 text-left text-sm font-medium text-black">ID Keluarga</th>
                <th class="px-4 py-2 text-left text-sm font-medium text-black">Nama Keluarga</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="anggota in anggotaKeluarga" :key="anggota.idKeluarga">
                <td class="px-4 py-2 text-sm text-gray-800">{{ anggota.idKeluarga }}</td>
                <td class="px-4 py-2 text-sm text-gray-800">{{ anggota.namaKeluarga }}</td>
              </tr>
            </tbody>
          </table>

          <div class="flex flex-row gap-5 mt-3">
            <div class="justify-end w-full">
              <button @click="closeModal" class="bg-gray-500 text-white py-2 px-4 rounded hover:bg-gray-600 mr-4">
                Kembali
              </button>
              <button @click="toPrintMuzakki(selectedData.idZakat)" class="bg-blue-700 text-white py-2 px-4 rounded hover:bg-blue-800">
                Print
              </button>
            </div>
            <div class="flex justify-end w-full">
              <button @click="handleDelete" class="bg-red-700 text-white py-2 px-4 rounded hover:bg-red-800 mr-4">
                Delete
              </button>
              <!-- Tombol Edit yang masuk ke mode edit -->
              <button @click="enableEditMode(selectedData.idZakat)" class="bg-green-700 text-white py-2 px-4 rounded hover:bg-green-800">
                Edit
              </button>
            </div>
          </div>
        </template>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { ref, onMounted, computed } from "vue";
import Api from "../api";
import router from "../router";

export default {
  name: "listZakat",
  setup() {
    const data = ref<any[]>([]);
    const loading = ref(false);
    const error = ref<string | null>(null);
    const anggotaKeluarga = ref<any[]>([]);
    const isModalOpen = ref(false);
    const selectedData = ref<any>(null);
    const searchQuery = ref("");
    const isSearching = ref(false);

    // Variabel untuk mode edit
    const isEditMode = ref(false);
    const editData = ref<any>({});
    const editAnggota = ref<string[]>([]);

    // Variabel untuk pagination
    const currentPage = ref(0);
    const pageSize = ref(20);
    const totalElements = ref(0);
    const totalPages = ref(0);

    // Fungsi format Rupiah
    const formatRupiah = (value: number): string => {
      return new Intl.NumberFormat("id-ID", {
        style: "currency",
        currency: "IDR",
        minimumFractionDigits: 0,
        maximumFractionDigits: 0,
      }).format(value);
    };

    const formattedData = computed(() => {
      return data.value.map((item) => ({
        ...item,
        zakatFitrahUang: item.zakatFitrahUang ? formatRupiah(item.zakatFitrahUang) : "-",
        infaq: item.infaq ? formatRupiah(item.infaq) : "-",
        zakatHarta: item.zakatHarta ? formatRupiah(item.zakatHarta) : "-",
      }));
    });

    const fetchData = async (page: number = 0) => {
      loading.value = true;
      try {
        const response = await Api.get(`/muzakki?page=${page}&size=${pageSize.value}`);
        data.value = response.data._embedded.muzakki;
        totalElements.value = response.data.page.totalElements;
        totalPages.value = response.data.page.totalPages;
        currentPage.value = response.data.page.number;
      } catch (err) {
        error.value = "Gagal mengambil data";
        console.error(err);
      } finally {
        loading.value = false;
      }
    };

    const searchMuzakki = async (query: string, page: number = 0) => {
      if (!query.trim()) {
        isSearching.value = false;
        fetchData(page);
        return;
      }

      loading.value = true;
      isSearching.value = true;
      try {
        const response = await Api.get(
          `/muzakki/search/findByNamaMuzakkiContaining?muzakkiName=${encodeURIComponent(query)}&page=${page}&size=${pageSize.value}`
        );
        data.value = response.data._embedded.muzakki;
        totalElements.value = response.data.page.totalElements;
        totalPages.value = response.data.page.totalPages;
        currentPage.value = response.data.page.number;
      } catch (err) {
        error.value = "Gagal melakukan pencarian";
        console.error(err);
      } finally {
        loading.value = false;
      }
    };

    const handleSearch = () => {
      currentPage.value = 0;
      searchMuzakki(searchQuery.value);
    };

    const goToPage = (page: number) => {
      if (page >= 0 && page < totalPages.value) {
        if (isSearching.value) {
          searchMuzakki(searchQuery.value, page);
        } else {
          fetchData(page);
        }
      }
    };

    const fetchAnggotaKeluarga = async (idZakat: number): Promise<void> => {
      try {
        const response = await Api.get(`/family/search/findByMuzakki_IdZakat?id_zakat=${idZakat}`);
        anggotaKeluarga.value = response.data._embedded.family;
      } catch (err) {
        console.error("Gagal mengambil data anggota keluarga", err);
      }
    };

    const deleteMuzakkiApi = async (idZakat: number) => {
      try {
        await Api.delete(`/muzakki/deleteMuzakki/${idZakat}`);
        console.log("Berhasil menghapus muzakki");
      } catch (err) {
        console.error("Gagal menghapus muzakki", err);
        throw err;
      }
    };

    const handleDelete = async () => {
      if (!selectedData.value) return;
      const confirmation = window.confirm(
        "Apakah Anda yakin ingin menghapus data ini? Data anggota keluarga yang terkait juga akan terhapus."
      );
      if (!confirmation) return;

      try {
        await deleteMuzakkiApi(selectedData.value.idZakat);
        data.value = data.value.filter((item: any) => item.idZakat !== selectedData.value.idZakat);
        closeModal();
      } catch (err) {
        console.error("Error saat menghapus data", err);
      }
    };

    const openModal = async (item: any) => {
      selectedData.value = item;
      await fetchAnggotaKeluarga(item.idZakat);
      isModalOpen.value = true;
    };

    const closeModal = () => {
      isModalOpen.value = false;
      selectedData.value = null;
      isEditMode.value = false;
    };

    const enableEditMode = (id: number) => {
      router.push({ name: 'editMuzakki', params: { id } });
    };

    const toPrintMuzakki = (id: number) => {
      router.push({name: "printZakat", params: {id} });
    }

    onMounted(() => {
      fetchData();
    });

    return {
      formattedData,
      data,
      loading,
      error,
      openModal,
      closeModal,
      selectedData,
      anggotaKeluarga,
      isModalOpen,
      isEditMode,
      enableEditMode,
      editData,
      editAnggota,
      handleDelete,
      toPrintMuzakki,
      // Pagination
      currentPage,
      pageSize,
      totalElements,
      totalPages,
      goToPage,
      // Search
      searchQuery,
      handleSearch
    };
  },
};
</script>

<style scoped>
/* Optional Scoped Styles */
</style>