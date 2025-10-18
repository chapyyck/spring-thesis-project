// Показать имя выбранного файла
document.getElementById('coverImage').addEventListener('change', function(e) {
    const fileName = e.target.files[0] ? e.target.files[0].name : 'Файл не выбран';
    document.getElementById('fileName').textContent = fileName;
});

// Drag and drop для загрузки файла
const fileUpload = document.querySelector('.file-upload');
const fileInput = document.getElementById('coverImage');

fileUpload.addEventListener('dragover', (e) => {
    e.preventDefault();
    fileUpload.classList.add('border-primary');
    fileUpload.style.backgroundColor = '#f0f0f0';
});

fileUpload.addEventListener('dragleave', () => {
    fileUpload.classList.remove('border-primary');
    fileUpload.style.backgroundColor = '';
});

fileUpload.addEventListener('drop', (e) => {
    e.preventDefault();
    fileUpload.classList.remove('border-primary');
    fileUpload.style.backgroundColor = '';
    if (e.dataTransfer.files.length) {
        fileInput.files = e.dataTransfer.files;
        document.getElementById('fileName').textContent = e.dataTransfer.files[0].name;
    }
});