import { createRouter, createWebHistory } from "vue-router"

import InputZakat from "../pages/InputZakat.vue";
import ListZakat from "../pages/ListZakat.vue";
import EditMuzakki from "../pages/EditMuzakki.vue";
import DataZakat from "../pages/DataZakat.vue";
import PrintZakat from "../pages/PrintZakat.vue";

const routes = [
  { path: "/", component: ListZakat },
  { path: "/inputZakat", component: InputZakat},
  { path: "/listZakat", component: ListZakat },
  { 
    path: "/editMuzakki/:id",  
    name: "editMuzakki",
    component: EditMuzakki,  
    props: true, 
  },
  {path: "/dataZakat", component: DataZakat},
  {
    path: "/printZakat/:id", 
    name: "printZakat",
    component: PrintZakat,
    props: true
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;