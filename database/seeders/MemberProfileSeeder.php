<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\MemberProfile;

class MemberProfileSeeder extends Seeder
{
    public function run(): void
    {
        MemberProfile::create([
            'user_id' => 2, 
            'phone' => '08123456789',
            'address' => 'Jl. Anggrek No. 10, Malang',
            'date_of_birth' => '2001-05-15'
        ]);
    }
}