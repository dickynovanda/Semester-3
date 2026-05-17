from PIL import Image
import shutil
import os

# 1. Buka gambar
img = Image.open("Mylove.jpg")
print("Gambar berhasil dibuka.")

# 2. Ubah ukuran gambar menjadi 200x200
resized = img.resize((200, 200))
resized.save("resized_image.jpg")
print(" resized_image.jpg berhasil dibuat.")

# 3. Buat salinan gambar hasil resize
shutil.copy("resized_image.jpg", "copied_image.jpg")
print(" copied_image.jpg berhasil dibuat.")

# 4. Pindahkan salinan ke folder lain
if not os.path.exists("output_folder"):
    os.mkdir("output_folder")

shutil.move("copied_image.jpg", "output_folder/copied_image.jpg")
print(" copied_image.jpg berhasil dipindahkan ke folder output_folder.")

# 5. Ubah format gambar dari JPG ke PNG
converted = img.convert("RGB")
converted.save("image_converted.png")
print(" image_converted.png berhasil dibuat dalam format PNG.")
