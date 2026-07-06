import axiosInstance from "../axios/axios.js";

const productRepository = {
    findAll: async () => {
        return await axiosInstance.get("/products");
    },
};

export default productRepository;