import Header from "../Header/Header.jsx";
import { Outlet } from "react-router";

const Layout = () => {
    return (
        <>
            <Header />
            <main>
                <Outlet />
            </main>
        </>
    );
};

export default Layout;