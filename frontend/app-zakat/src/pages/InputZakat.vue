<template>
  <h2 class="text-2xl font-semibold text-left mb-5">Input Zakat Baru</h2>
    <div class="container  p-8 w-full bg-[#fefefe] rounded ">
  
      <!-- Form Zakat -->
      <form @submit.prevent="handleSubmit">
        <div class="grid grid-cols-2 grid-rows-8 gap-x-16 w-4/5 mx-auto">
          <!-- Nama Amil -->
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">Nama Amil</label>
            <input
              type="text"
              name="amil"
              placeholder="Masukkan nama amil"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.amil"
            />
          </div>
  
          <!-- Nama Muzakki -->
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">Nama Muzakki</label>
            <input
              type="text"
              name="muzakki"
              placeholder="Masukkan nama muzakki"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.muzakki"
            />
          </div>
  
          <!-- No Telpon -->
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">No Telepon/WA</label>
            <input
              type="text"
              name="noTelp"
              placeholder="Masukkan No Telpon/WA"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.noTelp"
            />
          </div>
  
          <!-- Alamat -->
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">Alamat</label>
            <input
              type="text"
              name="alamat"
              placeholder="Masukkan alamat"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.alamat"
            />
          </div>
  
          <!-- Zakat Harta -->
          <div class="col-span-2">
            <MoneyInput
              label="Zakat Harta"
              name="zakatHarta"
              placeholder="Masukkan Zakat Harta"
              :reset="resetFlag"
              @change="(value) => handleMoneyInputChange('zakatHarta', value)"
            />
          </div>
  
          <!-- Infaq/Sadaqah -->
          <div class="col-span-2 row-start-4">
            <MoneyInput
              label="Infaq atau Sadaqah"
              name="infaq"
              placeholder="Masukkan Infaq atau Sadaqah"
              :reset="resetFlag"
              @change="(value) => handleMoneyInputChange('infaq', value)"
            />
          </div>
  
          <!-- Jumlah Orang (untuk fitrah dan input anggota keluarga) -->
          <div class="col-span-2 row-start-5">
            <label class="block text-sm font-medium text-gray-700 mb-2">Jumlah Orang</label>
            <input
              type="number"
              placeholder="Masukkan Jumlah Orang"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.jmlOrang"
            />
          </div>
  
          <!-- Beras dalam KG -->
          <div class="row-start-6">
            <label class="block text-sm font-medium text-gray-700 mb-2">Beras (KG)</label>
            <input
              type="number"
              placeholder="Masukkan Jumlah Beras Dalam KG"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.berasKg"
            />
          </div>
  
          <!-- Beras dalam Liter -->
          <div class="row-start-6">
            <label class="block text-sm font-medium text-gray-700 mb-2">Beras (Liter)</label>
            <input
              type="number"
              placeholder="Masukkan Jumlah Beras Dalam Liter"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.berasLiter"
            />
          </div>
  
          <!-- Zakat Fitrah -->
          <div class="col-span-2">
            <MoneyInput
              label="Zakat Fitrah"
              name="zakatFitrah"
              placeholder="Masukkan Zakat Fitrah"
              :reset="resetFlag"
              @change="(value) => handleMoneyInputChange('zakatFitrah', value)"
            />
          </div>
  
          <!-- Keterangan -->
          <div class="col-span-2 row-start-8">
            <label class="block text-sm font-medium text-gray-700 mb-2">Keterangan</label>
            <input
              type="text"
              name="keterangan"
              placeholder="Masukkan keterangan"
              class="w-full p-2 bg-gray-100 rounded-lg border mb-4 border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.keterangan"
            />
          </div>
        </div>
  
        <!-- Bagian Input Anggota Keluarga Secara Dinamis -->
        <div class="mt-4 w-4/5 mx-auto">
          <label class="block text-sm font-medium text-gray-700 mb-2">Anggota Keluarga :</label>
          <div v-for="(anggota, index) in formData.anggotaKeluarga" :key="index" class="mb-4">
            <input
              type="text"
              :name="`anggotaKeluarga-${index}`"
              :placeholder="`Masukkan Nama Anggota Keluarga ${index + 2}`"
              class="w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800"
              v-model="formData.anggotaKeluarga[index]"
            />
          </div>
        </div>

        <div class="grid grid-cols-2 w-4/5 mx-auto gap-x-10 mt-10 mb-5">
          <div>
            <!-- total uang zakat -->
            <span class="text-gray-700 font-bold">Total Uang : {{ calculateZakat }}</span>
          </div>
          <div class="flex justify-end">
            <button
              type="submit"
              class="px-6 py-2 bg-[#1A452A] text-white font-semibold rounded-lg shadow hover:bg-green-800 hover:shadow-lg transition duration-300 hover:cursor-pointer"
            >
              Submit Zakat
            </button>
        </div>
        </div>
      </form>
    </div>
  </template>
  
  <script lang="ts">
  import { computed, defineComponent, reactive, ref, watch } from "vue";
  import MoneyInput from "../components/MoneyInput.vue";
  import axios from "axios";
  import router from "../router";
  
  export default defineComponent({
    name: "InputZakat",
    components: { MoneyInput },
    setup() {
      // Fungsi untuk memformat angka ke format Rupiah
      function formatRupiah(num: string): string {
        const numericValue = num.replace(/\D/g, "");
        if (numericValue === "") return "";
        return new Intl.NumberFormat("id-ID", {
          style: "currency",
          currency: "IDR",
          minimumFractionDigits: 0,
        }).format(parseInt(numericValue, 10));
      }
  
      const totalUang = ref(0);
      const resetFlag = ref(false);
      const berasDikonversi = ref("");
  
      const formData = reactive({
        amil: "",
        muzakki: "",
        noTelp: "",
        alamat: "",
        zakatHarta: "",
        infaq: "",
        jmlOrang: "",
        zakatFitrah: "",
        berasKg: "",
        berasLiter: "",
        keterangan: "",
        tglTerima: "",
        anggotaKeluarga: [] as string[],
      });

        // Definisikan tipe untuk field yang digunakan pada input uang
        type MoneyField = "zakatHarta" | "infaq" | "zakatFitrah";

        // Fungsi hanya menerima field yang sesuai tipe MoneyField
        const handleMoneyInputChange = (field: MoneyField, value: string) => {
        formData[field] = value;
        };

  
      // Pantau perubahan nilai jmlOrang dan sesuaikan array anggotaKeluarga
      watch(
        () => formData.jmlOrang,
        (newVal) => {
            const count = parseInt(newVal) || 0;
            // Hitung jumlah field yang diinginkan: jumlah orang - 1
            const desiredLength = Math.max(0, count - 1);
            if (desiredLength > formData.anggotaKeluarga.length) {
            // Tambahkan elemen kosong sampai panjang array mencapai desiredLength
            for (let i = formData.anggotaKeluarga.length; i < desiredLength; i++) {
                formData.anggotaKeluarga.push("");
            }
            } else {
            // Jika lebih, pangkas array agar sesuai
            formData.anggotaKeluarga.splice(desiredLength);
            }
        }
      );
  
      const calculateZakat = computed(() => {
        const fitrah = parseInt(formData.zakatFitrah) || 0;
        const harta = parseInt(formData.zakatHarta) || 0;
        const infaq = parseInt(formData.infaq) || 0;
        totalUang.value = fitrah + harta + infaq;
        return formatRupiah(totalUang.value.toString());
      });

      const handleSubmit = async () => {
        const today = new Date();
        formData.tglTerima = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, "0")}-${String(today.getDate()).padStart(2, "0")}`;

        const beras = ref(0);
        if (formData.berasLiter != "" && formData.berasKg == "") {
          beras.value = parseInt(formData.berasLiter);
          berasDikonversi.value = `${beras.value} Liter`;
        } else if (formData.berasKg != "" && formData.berasLiter == "") {
          beras.value = 0.8 * parseInt(formData.berasKg);
          berasDikonversi.value = `${beras.value.toFixed(2)} Liter (dari ${formData.berasKg} kg)`;
        } else {
          berasDikonversi.value = "-";
        }

        const payload = {
          tahunHijriah: "1446H",
          namaAmil: formData.amil,
          namaMuzakki: formData.muzakki,
          alamat: formData.alamat,
          noTelp: formData.noTelp,
          jumlahAnggota: parseInt(formData.jmlOrang) || 0,
          zakatHarta: formData.zakatHarta || 0,
          infaq: formData.infaq || 0,
          zakatFitrahUang: formData.zakatFitrah || 0,
          zakatFitrahBeras: beras.value || 0,
          tglTerima: formData.tglTerima,
          keterangan: formData.keterangan,
          anggotaKeluarga: formData.anggotaKeluarga,
        };

        try {
          // 1. Simpan data ke database
          await axios.post("http://localhost:8080/muzakki/submitMuzakki", payload);
          
          // 2. Cari data yang baru disimpan berdasarkan nama dan tanggal
          const searchResponse = await axios.get(
            `http://localhost:8080/muzakki/search/findByNamaMuzakkiAndTglTerima?nama=${encodeURIComponent(formData.muzakki)}&tgl=${formData.tglTerima}`
          );
          
          console.log("Search Response:", searchResponse.data);

          if (searchResponse.data && 
              searchResponse.data._embedded && 
              searchResponse.data._embedded.muzakki && 
              searchResponse.data._embedded.muzakki.length > 0) {
            
            const muzakkiData = searchResponse.data._embedded.muzakki[0];
            
            if (muzakkiData.idZakat) {
              // 3. Redirect ke halaman print dengan ID yang ditemukan
              router.push({
                name: "printZakat",
                params: { id: muzakkiData.idZakat }
              });
            } else {
              throw new Error("ID tidak ditemukan dalam data");
            }
          } else {
            throw new Error("Data tidak ditemukan setelah disimpan");
          }
        } catch (error) {
          console.error("Error:", error);
          alert("Terjadi kesalahan saat menyimpan data. Silakan coba lagi.");
        }
      };

      return {
        formData,
        handleMoneyInputChange,
        calculateZakat,
        handleSubmit,
        totalUang,
        resetFlag,
        formatRupiah,
        berasDikonversi
      };
    },
  });
</script>
  
<style scoped>

</style>