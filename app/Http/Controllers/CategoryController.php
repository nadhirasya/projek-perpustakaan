<?php

namespace App\Http\Controllers;

use App\Models\Category;
use Illuminate\Http\Request;

class CategoryController extends Controller
{
    public function create(Request $request)
    {
        $category = Category::create([
            'name' => $request->name,
            'description' => $request->description
        ]);

        return response()->json([
            'success' => true,
            'message' => 'Kategori buku berhasil ditambahkan',
            'data' => $category
        ]);
    }

    public function getAll()
    {
        $categories = Category::all();

        return response()->json([
            'success' => true,
            'message' => 'Daftar semua kategori perpustakaan',
            'data' => $categories
        ]);
    }

    public function getOne($id)
    {
        $category = Category::find($id);

        if (!$category) {
            return response()->json([
                'success' => false,
                'message' => 'Kategori tidak ditemukan'
            ], 404);
        }

        return response()->json([
            'success' => true,
            'message' => 'Detail kategori berhasil diambil',
            'data' => $category
        ]);
    }
}