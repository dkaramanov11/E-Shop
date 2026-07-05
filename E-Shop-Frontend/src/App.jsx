import Products from "./ui/components/products/Products/Products.jsx";
import React from 'react';
import {Container} from "@mui/material";

function App() {
    const products = [
        {
            "id" : 1,
            "name": "Nike Shoes",
            "price": 5900,
            "quantity": 20,
        },
        {
            "id" : 2,
            "name": "Adidas Shoes",
            "price": 4000,
            "quantity": 25,
        },
        {
            "id" : 3,
            "name": "Puma Shoes",
            "price": 2900,
            "quantity": 30,
        },
        {
            "id" : 4,
            "name": "Nike Shirt",
            "price": 5900,
            "quantity": 20,
        },
        {
            "id" : 5,
            "name": "Adidas Shirt",
            "price": 4000,
            "quantity": 25,
        },
        {
            "id" : 6,
            "name": "Puma Shirt",
            "price": 2900,
            "quantity": 30,
        },
        {
            "id" : 7,
            "name": "Nike Shorts",
            "price": 5900,
            "quantity": 20,
        },
        {
            "id" : 8,
            "name": "Adidas Shorts",
            "price": 4000,
            "quantity": 25,
        },
        {
            "id" : 9,
            "name": "Puma Shorts",
            "price": 2900,
            "quantity": 30,
        }
    ];

    return (
        <Container maxWidth="lg">
            <Products products={products}/>
        </Container>
    );
}

export default App;