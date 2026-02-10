<template>
  <h2 class="text-2xl font-semibold text-left mb-5">Edit Muzakki</h2>
  <div class="bg-[#fefefe] min-h-screen p-8">
    <div v-if="loading" class="text-center">Loading Data Muzakki...</div>
    <div v-else class="flex justify-center">
      <p v-if="error" class="text-red-600">{{ error }}</p>
      <form v-else @submit.prevent="handleUpdate" class="w-3/4">
        <!-- Nama Amil -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Nama Amil</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="editData.namaAmil"
          />
        </div>
        <!-- Nama Muzakki -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Nama Muzakki</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="editData.namaMuzakki"
          />
        </div>
        <!-- Grid untuk Nomor Telepon & Alamat -->
        <div class="grid grid-cols-2 gap-x-10 mt-5 mb-5">
          <!-- Nomor Telepon -->
          <div>
            <label class="block text-sm font-medium text-gray-700">Nomor Telepon</label>
            <input
              type="text"
              class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
              v-model="editData.noTelp"
            />
          </div>
          <!-- Alamat -->
          <div>
            <label class="block text-sm font-medium text-gray-700">Alamat Muzakki</label>
            <input
              type="text"
              class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
              v-model="editData.alamat"
            />
          </div>
        </div>
        <!-- Zakat Harta (diformat hanya angkanya) -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Zakat Harta</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="formattedZakatHarta"
          />
        </div>
        <!-- Infaq / Sadaqah (diformat hanya angkanya) -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Infaq / Sadaqah</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="formattedInfaq"
          />
        </div>
        <!-- Grid untuk Jumlah Jiwa & Fitrah Beras -->
        <div class="grid grid-cols-2 gap-x-10 mt-5 mb-5">
          <!-- Jumlah Jiwa -->
          <div>
            <label class="block text-sm font-medium text-gray-700">Jumlah Jiwa</label>
            <input
              type="text"
              class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
              v-model="editData.jumlahAnggota"
            />
          </div>
          <!-- Fitrah Beras -->
          <div>
            <label class="block text-sm font-medium text-gray-700">Beras (Liter)</label>
            <input
              type="text"
              class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
              v-model="editData.zakatFitrahBeras"
            />
          </div>
        </div>
        <!-- Zakat Fitrah (diformat hanya angkanya) -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Zakat Fitrah</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="formattedZakatFitrahUang"
          />
        </div>
        <!-- Keterangan -->
        <div class="mt-5 mb-5">
          <label class="text-sm font-medium text-gray-700">Keterangan</label>
          <input
            type="text"
            class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
            v-model="editData.keterangan"
          />
        </div>
        <!-- Anggota Keluarga -->
        <label class="text-sm font-medium text-gray-700">Anggota Keluarga :</label>
        <div v-for="(item, index) in editKeluarga" :key="index">
          <div class="mt-5 mb-5">
            <input
              type="text"
              class="flex-1 w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
              v-model="editKeluarga[index]"
            />
          </div>
        </div>

        <!-- Tombol Cancel & Save -->
        <div class="flex justify-end gap-4 mt-4 pb-4">
          <button
            type="button"
            @click="cancelEdit"
            class="bg-gray-500 text-white py-2 px-4 rounded"
          >
            Cancel
          </button>
          <button
            type="submit"
            class="bg-green-800 text-white py-2 px-4 rounded"
          >
            Save
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, reactive, ref, onMounted, computed } from "vue";
import { useRouter } from "vue-router";
import Api from "../api";

export default defineComponent({
  name: "EditMuzakki",
  props: {
    id: {
      type: String,
      required: true,
    },
  },
  setup(props) {
    const router = useRouter();
    const loading = ref(false);
    const error = ref<string | null>(null);

    // Objek reaktif untuk data muzakki
    const editData = reactive({
      namaAmil: "",
      namaMuzakki: "",
      noTelp: "",
      alamat: "",
      zakatHarta: "",
      infaq: "",
      jumlahAnggota: "",
      zakatFitrahUang: "",
      zakatFitrahBeras: "",
      keterangan: "",
      tglTerima: "",
    });

    const editKeluarga = ref<string[]>([]);

    // Fungsi untuk memformat angka ke format desimal (dengan pemisah ribuan) tanpa "Rp"
    const formatNumber = (value: number): string => {
      return new Intl.NumberFormat("id-ID", {
        style: "decimal",
        minimumFractionDigits: 0,
        maximumFractionDigits: 0,
      }).format(value);
    };

    // Computed property untuk Zakat Harta
    const formattedZakatHarta = computed({
      get() {
        const num = Number(editData.zakatHarta);
        if (!editData.zakatHarta || isNaN(num)) return "";
        return formatNumber(num);
      },
      set(value: string) {
        const numeric = value.replace(/[^0-9]/g, "");
        editData.zakatHarta = numeric;
      },
    });

    // Computed property untuk Infaq / Sadaqah
    const formattedInfaq = computed({
      get() {
        const num = Number(editData.infaq);
        if (!editData.infaq || isNaN(num)) return "";
        return formatNumber(num);
      },
      set(value: string) {
        const numeric = value.replace(/[^0-9]/g, "");
        editData.infaq = numeric;
      },
    });

    // Computed property untuk Zakat Fitrah (uang)
    const formattedZakatFitrahUang = computed({
      get() {
        const num = Number(editData.zakatFitrahUang);
        if (!editData.zakatFitrahUang || isNaN(num)) return "";
        return formatNumber(num);
      },
      set(value: string) {
        const numeric = value.replace(/[^0-9]/g, "");
        editData.zakatFitrahUang = numeric;
      },
    });

    // Ambil data muzakki berdasarkan ID dari API
    const fetchData = async () => {
      loading.value = true;
      try {
        const response = await Api.get(`/muzakki/${props.id}`);
        const data = response.data;
        // Isi nilai editData dengan data yang diterima
        editData.namaAmil = data.namaAmil || "";
        editData.namaMuzakki = data.namaMuzakki || "";
        editData.noTelp = data.noTelp || "";
        editData.alamat = data.alamat || "";
        editData.zakatHarta = data.zakatHarta || "";
        editData.infaq = data.infaq || "";
        editData.jumlahAnggota = data.jumlahAnggota || "";
        editData.zakatFitrahUang = data.zakatFitrahUang || "";
        editData.zakatFitrahBeras = data.zakatFitrahBeras || "";
        editData.keterangan = data.keterangan || "";
        editData.tglTerima = data.tglTerima || "";
      } catch (err) {
        error.value = "Gagal mengambil data";
        console.error(err);
      } finally {
        loading.value = false;
      }
    };

    const fetchAnggotaKeluarga = async () => {
      try {
        const response = await Api.get(`/family/search/findByMuzakki_IdZakat?id_zakat=${props.id}`);
        const data = response.data;
        // Jika respons API berisi _embedded.family, maka ambil array tersebut
        if (data && data._embedded && data._embedded.family) {
          // Mapping setiap objek keluarga ke namaKeluarga (Anda juga bisa mengubahnya menjadi objek jika diperlukan)
          editKeluarga.value = data._embedded.family.map((member: any) => member.namaKeluarga);
        } else {
          editKeluarga.value = [];
        }
      } catch (err) {
        console.error("Gagal mengambil data anggota keluarga", err);
      }
    };



    // Fungsi untuk meng-update data muzakki melalui API
    const handleUpdate = async () => {
      try {
        // Bersihkan nilai untuk field currency dengan menghapus "Rp", spasi, dan titik.
        const cleanedZakatHarta = editData.zakatHarta
          ? editData.zakatHarta.replace(/[Rp\s.]/g, "")
          : "";
        const cleanedInfaq = editData.infaq
          ? editData.infaq.replace(/[Rp\s.]/g, "")
          : "";
        const cleanedZakatFitrahUang = editData.zakatFitrahUang
          ? editData.zakatFitrahUang.replace(/[Rp\s.]/g, "")
          : "";
        
          // Untuk zakatFitrahBeras, bersihkan dt terlebih dahulu.
        let cleanedZakatFitrahBeras = editData.zakatFitrahBeras
          ? editData.zakatFitrahBeras.replace(/[Rp\s.]/g, "")
          : "";
        // Jika nilai yang dihasilkan berformat seperti "1200" (dari "12.00"), bagi dengan 100 agar mendapatkan "12"
        if (cleanedZakatFitrahBeras.length > 2) {
          const numZakatFitrahBeras = parseFloat(cleanedZakatFitrahBeras);
          if (numZakatFitrahBeras >= 100) {
            cleanedZakatFitrahBeras = (numZakatFitrahBeras / 100).toString();
          }
        }

        // Pastikan anggota keluarga sudah berupa array string
        const plainAnggotaKeluarga = Array.isArray(editKeluarga.value)
          ? editKeluarga.value.map(String)
          : [];

        // Bangun payload sesuai dengan format JSON yang dibutuhkan oleh backend.
        const payload = {
          namaMuzakki: editData.namaMuzakki,
          namaAmil: editData.namaAmil,
          alamat: editData.alamat,
          noTelp: editData.noTelp,
          jumlahAnggota: Number(editData.jumlahAnggota),
          zakatHarta: cleanedZakatHarta,         // dikirim sebagai string, misalnya "1500000"
          infaq: cleanedInfaq,                   // misalnya "600000"
          zakatFitrahUang: cleanedZakatFitrahUang, // misalnya "250000"
          zakatFitrahBeras: cleanedZakatFitrahBeras, // misalnya "12"
          tglTerima: editData.tglTerima,
          keterangan: editData.keterangan,
          anggotaKeluarga: plainAnggotaKeluarga
        };

        console.log("Payload update:", payload);
        // Lakukan PUT request ke endpoint update dengan ID yang didapat dari props.
        const response = await Api.put(`/muzakki/updateMuzakki/${props.id}`, payload);

        // Tampilkan alert bahwa data telah berhasil diubah.
        alert("Data telah berhasil diubah!");
        // Navigasi kembali ke halaman daftar.
        router.push("/listZakat");
      } catch (err) {
        console.error("Error updating data:", err);
        alert("Gagal mengubah data!");
      }
    };

    const cancelEdit = () => {
      router.push("/listZakat");
    };

    onMounted(() => {
      fetchAnggotaKeluarga();
      fetchData();
    });

    return {
      editData,
      loading,
      error,
      handleUpdate,
      cancelEdit,
      formattedZakatHarta,
      formattedInfaq,
      formattedZakatFitrahUang,
      editKeluarga,
      fetchAnggotaKeluarga,
    };
  },
});
</script>