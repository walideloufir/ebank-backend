import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import Login from "./pages/Login";
import ProtectedRoute from "./components/ProtectedRoute";

import CreateClient from "./pages/agent/CreateClient";
import CreateAccount from "./pages/agent/CreateAccount";
import Dashboard from "./pages/client/Dashboard";
import Transfer from "./pages/client/Transfer";

export default function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/login" element={<Login />} />

                <Route
                    path="/agent/create-client"
                    element={
                        <ProtectedRoute role="ROLE_AGENT_GUICHET">
                            <CreateClient />
                        </ProtectedRoute>
                    }
                />
                <Route
                    path="/agent/create-account"
                    element={
                        <ProtectedRoute role="ROLE_AGENT_GUICHET">
                            <CreateAccount />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/client/dashboard"
                    element={
                        <ProtectedRoute role="ROLE_CLIENT">
                            <Dashboard />
                        </ProtectedRoute>
                    }
                />
                <Route
                    path="/client/transfer"
                    element={
                        <ProtectedRoute role="ROLE_CLIENT">
                            <Transfer />
                        </ProtectedRoute>
                    }
                />

                <Route path="/agent" element={<Navigate to="/agent/create-client" replace />} />
                <Route path="/client" element={<Navigate to="/client/dashboard" replace />} />
                <Route path="*" element={<Navigate to="/login" replace />} />
            </Routes>
        </BrowserRouter>
    );
}
