<?php

namespace App\Http\Controllers;

<<<<<<< HEAD
use Illuminate\Http\Request;
use App\Models\Loan;
=======
use App\Models\Loan;
use Illuminate\Http\Request;
>>>>>>> 2346ec8 (feat: complete full UAP project structure)

class LoanController extends Controller
{
    public function index()
    {
        $loans = Loan::with(['user', 'book'])->get();
<<<<<<< HEAD
        return response()->json($loans);
=======
        return response()->json(['data' => $loans], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }

    public function show($id)
    {
<<<<<<< HEAD
        $loan = Loan::with(['user', 'book'])->findOrFail($id);
        return response()->json($loan);
=======
        $loan = Loan::with(['user', 'book'])->find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }
        return response()->json(['data' => $loan], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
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
<<<<<<< HEAD

        return response()->json([
            'message' => 'Peminjaman berhasil ditambahkan',
            'data' => $loan
        ]);
=======
        return response()->json(['message' => 'Peminjaman berhasil dicatat', 'data' => $loan], 201);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }

    public function update(Request $request, $id)
    {
<<<<<<< HEAD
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
=======
        $loan = Loan::find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }

        $loan->update($request->all());
        return response()->json(['message' => 'Status peminjaman diupdate', 'data' => $loan], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }

    public function destroy($id)
    {
<<<<<<< HEAD
        $loan = Loan::findOrFail($id);
        $loan->delete();

        return response()->json([
            'message' => 'Data berhasil dihapus'
        ]);
=======
        $loan = Loan::find($id);
        
        if (!$loan) {
            return response()->json(['message' => 'Data peminjaman tidak ditemukan'], 404);
        }

        $loan->delete();
        return response()->json(['message' => 'Data peminjaman dihapus'], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }
}