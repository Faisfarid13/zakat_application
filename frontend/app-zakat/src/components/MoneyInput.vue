<template>
  <div>
    <label class="block text-sm font-medium text-gray-700">{{ label }}</label>
    <input
      type="text"
      :placeholder="placeholder"
      :class="className"
      :value="formattedValue"
      @input="handleInputChange"
      inputmode="numeric"
    />
    <!-- Input tersembunyi untuk menyimpan nilai asli tanpa format -->
    <input type="hidden" :value="value" :name="name" />
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, watch } from "vue";

export default defineComponent({
  name: "MoneyInput",
  props: {
    label: {
      type: String,
      required: true,
    },
    name: {
      type: String,
      required: true,
    },
    placeholder: {
      type: String,
      default: "Masukkan jumlah",
    },
    className: {
      type: String,
      default:
        "w-full p-2 bg-gray-100 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-green-800 mt-2",
    },
    initialValue: {
      type: String,
      default: "",
    },
    reset: {
      type: Boolean,
      default: false,
    },
  },
  emits: ["change"],
  setup(props, { emit }) {
    const value = ref<string>(props.initialValue);
    const formattedValue = ref<string>(formatRupiah(props.initialValue));

    // Fungsi format untuk mengubah angka menjadi format rupiah (dengan pemisah ribuan)
    function formatRupiah(num: string): string {
      const numericValue = num.replace(/\D/g, "");
      if (numericValue === "") return "";
      return new Intl.NumberFormat("en-US").format(parseInt(numericValue));
    }

    const handleInputChange = (e: Event) => {
      const inputValue = (e.target as HTMLInputElement).value;
      const rawValue = inputValue.replace(/\D/g, "");
      value.value = rawValue;
      formattedValue.value = formatRupiah(inputValue);
      // Emit nilai asli dan nilai terformat ke parent
      emit("change", rawValue, formattedValue.value);
    };

    // Jika props.initialValue berubah, perbarui nilai internal
    watch(
      () => props.initialValue,
      (newValue) => {
        value.value = newValue;
        formattedValue.value = formatRupiah(newValue);
      }
    );

    // Watch props.reset untuk mereset nilai saat reset menyala
    watch(
      () => props.reset,
      (newReset) => {
        if (newReset) {
          value.value = "";
          formattedValue.value = "";
        }
      }
    );

    return {
      value,
      formattedValue,
      handleInputChange,
    };
  },
});
</script>

<style scoped>
/* Optional Scoped Styles */
</style>