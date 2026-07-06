import React from 'react';
import {Box, CircularProgress} from "@mui/material";
import Products from "../../components/products/Products/Products.jsx";
import useProducts from "../../../hooks/useProducts.js";
import "./ProductsPage.css";

const ProductsPage = () => {
    const {products, loading} = useProducts();

    return (
        <Box className="products-box">
            {loading && (
                <Box className="progress-box">
                    <CircularProgress/>
                </Box>
            )}
            {!loading && <Products products={products}/>}
        </Box>
    );
};

export default ProductsPage;
