<?php

namespace App\Http\Controllers;

use App\Models\MemberProfile;
use Illuminate\Http\Request;

class MemberProfileController extends Controller
{
    public function index()
    {
        $profiles = MemberProfile::with('user')->get();
        return response()->json(['success' => true, 'data' => $profiles], 200);
    }

    public function show($id)
    {
        $profile = MemberProfile::with('user')->find($id);
        
        if (!$profile) {
            return response()->json(['success' => false, 'message' => 'Profil tidak ditemukan'], 404);
        }
        return response()->json(['success' => true, 'data' => $profile], 200);
    }

    public function store(Request $request)
    {
        $request->validate([
            'user_id' => 'required|exists:users,id',
            'phone' => 'required|string',
            'address' => 'required|string',
        ]);

        $existingProfile = MemberProfile::where('user_id', $request->user_id)->first();
        if ($existingProfile) {
            return response()->json([
                'success' => false, 
                'message' => 'Gagal! User ini sudah memiliki profil.'
            ], 400);
        }

        $profile = MemberProfile::create($request->all());

        return response()->json([
            'success' => true, 
            'message' => 'Profil berhasil dibuat', 
            'data' => $profile
        ], 201);
    }
    
    public function update(Request $request, $id)
    {
        $profile = MemberProfile::find($id);

        if (!$profile) {
            return response()->json([
                'success' => false, 
                'message' => 'Profil tidak ditemukan'
            ], 404);
        }

        $request->validate([
            'phone' => 'sometimes|required|string',
            'address' => 'sometimes|required|string',
        ]);

        $profile->update($request->all());

        return response()->json([
            'success' => true, 
            'message' => 'Profil berhasil diperbarui', 
            'data' => $profile
        ], 200);
    }

    public function destroy($id)
    {
        // Pastikan satpam Middleware CheckRole sudah kamu benerin ya!
        $profile = MemberProfile::find($id);

        if (!$profile) {
            return response()->json([
                'success' => false, 
                'message' => 'Profil tidak ditemukan'
            ], 404);
        }

        $profile->delete();

        return response()->json([
            'success' => true, 
            'message' => 'Profil berhasil dihapus'
        ], 200);
    }
}