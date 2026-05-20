<?php

namespace App\Http\Controllers;

use App\Models\Loan;
use Illuminate\Http\Request;

class LoanController extends Controller
{
    public function index()
    {
        $loans = Loan::with(['user', 'book'])->get();
        return response()->json(['data' => $loans], 200);
    }

    public function show($id)
    {
        $loan = Loan::with(['user', 'book'])->find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }
        return response()->json(['data' => $loan], 200);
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
        return response()->json(['message' => 'Peminjaman berhasil dicatat', 'data' => $loan], 201);
    }

    public function update(Request $request, $id)
    {
        $loan = Loan::find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }

        $loan->update($request->all());
        return response()->json(['message' => 'Status peminjaman diupdate', 'data' => $loan], 200);
    }

    public function destroy($id)
    {
        $loan = Loan::find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }

        $loan->delete();
        return response()->json(['message' => 'Data peminjaman dihapus'], 200);
    }
}