<script lang="ts">
  import { onMounted, ref, computed, reactive } from 'vue';
  import Api from '../api';

  export default{
    name: "PrintZakat",
    props: {
      id: {
        type: String,
        required: true,
      },
    },
    setup(props){
      const loading = ref(false);
      const error = ref<string | null>(null);
      const anggotaKeluarga = ref<any[]>([]);

      const data = reactive({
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
      
      const printPage = () => {
        window.print();
      };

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
          const num = Number(data.zakatHarta);
          if (!data.zakatHarta || isNaN(num)) return "";
          return formatNumber(num);
        },
        set(value: string) {
          const numeric = value.replace(/[^0-9]/g, "");
          data.zakatHarta = numeric;
        },
      });

      // Computed property untuk Infaq / Sadaqah
      const formattedInfaq = computed({
        get() {
          const num = Number(data.infaq);
          if (!data.infaq || isNaN(num)) return "";
          return formatNumber(num);
        },
        set(value: string) {
          const numeric = value.replace(/[^0-9]/g, "");
          data.infaq = numeric;
        },
      });

      // Computed property untuk Zakat Fitrah (uang)
      const formattedZakatFitrahUang = computed({
        get() {
          const num = Number(data.zakatFitrahUang);
          if (!data.zakatFitrahUang || isNaN(num)) return "";
          return formatNumber(num);
        },
        set(value: string) {
          const numeric = value.replace(/[^0-9]/g, "");
          data.zakatFitrahUang = numeric;
        },
      });

      const fetchData = async () => {
        loading.value = true;
        try {
          const response = await Api.get(`/muzakki/${props.id}`);
          const restData = response.data;
          // Isi nilai Data dengan data yang diterima
          data.namaAmil = restData.namaAmil || "";
          data.namaMuzakki = restData.namaMuzakki || "";
          data.noTelp = restData.noTelp || "";
          data.alamat = restData.alamat || "";
          data.zakatHarta = restData.zakatHarta || "";
          data.infaq = restData.infaq || "";
          data.jumlahAnggota = restData.jumlahAnggota || "";
          data.zakatFitrahUang = restData.zakatFitrahUang || "";
          data.zakatFitrahBeras = restData.zakatFitrahBeras || "";
          data.keterangan = restData.keterangan || "";
          data.tglTerima = restData.tglTerima || "";
          console.log(restData);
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
          anggotaKeluarga.value = data._embedded.family.map((member: any) => member.namaKeluarga);
        } else {
          anggotaKeluarga.value = [];
        }
      } catch (err) {
        console.error("Gagal mengambil data anggota keluarga", err);
      }
    };

      onMounted(() => {
        fetchData();
        fetchAnggotaKeluarga();
      });

      return{
        data,
        loading,
        error,
        anggotaKeluarga,
        formattedZakatHarta,
        formattedInfaq,
        formattedZakatFitrahUang,
        printPage,
      };
    }
  }
</script>

<template>
  <div>
    <div id="print-area" class="max-w-[700px] mx-auto bg-white p-8 shadow-lg rounded-lg print:shadow-none print:rounded-none print:p-0">
    <!-- Tombol Print, hanya tampil di layar -->
    <div class="mb-6 flex justify-end print:hidden">
      <button
        @click="printPage"
        class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 transition"
      >
        Print Bukti
      </button>
    </div>
    <div class="text-center mb-6">
      <h1 class="text-3xl font-bold mb-2">Bukti Penerimaan Zakat</h1>
      <p class="text-lg">Tahun {{ new Date().getFullYear() }}</p>
      <hr class="my-4 border-t-2 border-gray-300" />
    </div>
    <div class="mb-6">
      <table class="w-full text-left">
        <tbody>
          <tr>
            <td class="font-semibold w-1/3">Tanggal Penerimaan</td>
            <td>: {{ data.tglTerima }}</td>
          </tr>
          <tr>
            <td class="font-semibold">Nama Amil</td>
            <td>: {{ data.namaAmil }}</td>
          </tr>
          <tr>
            <td class="font-semibold">Nama Muzakki</td>
            <td>: {{ data.namaMuzakki }}</td>
          </tr>
          <tr>
            <td class="font-semibold">Alamat</td>
            <td>: {{ data.alamat }}</td>
          </tr>
          <tr>
            <td class="font-semibold">No. Telp</td>
            <td>: {{ data.noTelp }}</td>
          </tr>
          <tr>
            <td class="font-semibold">Jumlah Anggota</td>
            <td>: {{ data.jumlahAnggota }}</td>
          </tr>
        </tbody>
      </table>
    </div>
    <div class="mb-6">
      <h2 class="font-semibold mb-2">Rincian Zakat & Infaq</h2>
      <table class="w-full text-left border border-gray-300">
        <tbody>
          <tr>
            <td class="border px-2 py-1 w-1/2">Zakat Fitrah Uang</td>
            <td class="border px-2 py-1">{{ formattedZakatFitrahUang }}</td>
          </tr>
          <tr>
            <td class="border px-2 py-1">Zakat Fitrah Beras (Liter)</td>
            <td class="border px-2 py-1">{{ data.zakatFitrahBeras }}</td>
          </tr>
          <tr>
            <td class="border px-2 py-1">Infaq</td>
            <td class="border px-2 py-1">{{ formattedInfaq }}</td>
          </tr>
          <tr>
            <td class="border px-2 py-1">Zakat Harta</td>
            <td class="border px-2 py-1">{{ formattedZakatHarta }}</td>
          </tr>
          <tr>
            <td class="border px-2 py-1">Keterangan</td>
            <td class="border px-2 py-1">{{ data.keterangan }}</td>
          </tr>
        </tbody>
      </table>
    </div>
    <div class="mb-6">
      <h2 class="font-semibold mb-2">Anggota Keluarga</h2>
      <ol class="list-decimal ml-6">
        <li v-for="(item, index) in anggotaKeluarga" :key="index">{{ item }}</li>
      </ol>
    </div>
    <div class="flex justify-between mt-12">
      <div>
        <p class="mb-16">Muzakki,</p>
        <p class="font-semibold underline">{{ data.namaMuzakki }}</p>
      </div>
      <div>
        <p class="mb-16">Amil,</p>
        <p class="font-semibold underline">{{ data.namaAmil }}</p>
      </div>
    </div>
    <div class="text-xs text-gray-400 mt-8 text-center print:text-black">
      <hr class="mb-2 border-t border-gray-300" />
      <p>Bukti ini dicetak otomatis dari sistem Zakat</p>
    </div>
  </div>
  </div>
</template>

<style scoped>
/* Hide print button when printing */
@media print {
  .print\:hidden {
    display: none !important;
  }
  #print-area {
    box-shadow: none !important;
    margin: 0 !important;
    padding: 0 !important;
    width: 100% !important;
    min-height: 0 !important;
  }
  body {
    background: white !important;
  }
}
</style>