<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Loan;

class LoanController extends Controller
{
    public function index()
    {
        $loans = Loan::with(['user', 'book'])->get();
        return response()->json($loans);
    }

    public function show($id)
    {
        $loan = Loan::with(['user', 'book'])->findOrFail($id);
        return response()->json($loan);
    }

    public function store(Request $request)
    {
        $request->validate([
            'user_id' => 'required|exists:users,id',
            'book_id' => 'required|exists:books,id',
            'loan_date' => 'required|date',
            'return_date' => 'nullable|date',
            'status' => 'required|string'
        ]);

        $loan = Loan::create($request->all());

        return response()->json([
            'message' => 'Peminjaman berhasil ditambahkan',
            'data' => $loan
        ]);
    }

    public function update(Request $request, $id)
    {
        $request->validate([
            'user_id' => 'required|exists:users,id',
            'book_id' => 'required|exists:books,id',
            'loan_date' => 'required|date',
            'return_date' => 'nullable|date',
            'status' => 'required|string'
        ]);

        $loan = Loan::findOrFail($id);
        $loan->update($request->all());

        return response()->json([
            'message' => 'Data berhasil diupdate',
            'data' => $loan
        ]);
    }

    public function destroy($id)
    {
        $loan = Loan::findOrFail($id);
        $loan->delete();

        return response()->json([
            'message' => 'Data berhasil dihapus'
        ]);
    }
}