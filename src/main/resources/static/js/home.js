document.addEventListener('DOMContentLoaded',function(){
	const showAddBtn = document.getElementById('showAddBtn');
	const formBox = document.getElementById('formBox');
	const resultBox = document.getElementById('resultBox');
	const submitAddBtn = document.getElementById('submitAddBtn');
	
	const resultMsg = document.getElementById('resultMsg');
	const resultId = document.getElementById('resultId');
	const resultStudentNo = document.getElementById('resultStudentNo');
	const resultName = document.getElementById('resultName');
	const resultGender = document.getElementById('resultGender');
	const resultGrade = document.getElementById('resultGrade');
	const resultMajor = document.getElementById('resultMajor');
	
	function toggleForm(){
		if(formBox.style.display === 'none' || formBox.style.display === ''){
			formBox.style.display = 'block';
		} else {
			formBox.style.display = 'none';
		}
	}
	
	function addStudent(){
		const student = {
			studentNo: document.getElementById('studentNo').value.trim(),
			name: document.getElementById('name').value.trim(),
			gender: document.getElementById('gender').value.trim(),
			grade: document.getElementById('grade').value.trim(),
			major: document.getElementById('major').value.trim()
		};
		
		if (!student.studentNo || !student.name || !student.gender || !student.grade || !student.major) {
		    resultBox.style.display = 'block';
		    resultMsg.textContent = '所有字段都不能为空';
		    resultMsg.style.color = 'red';
		    return;
		}
		
		fetch('/students/add',{
			method: 'POST',
			headers: {
				'Content-TYPE':'application/json'
			},
			body: JSON.stringify(student)
		})
		.then(async function(response){
			const text = await response.text();
			
			if(!response.ok){
				throw new Error(text || '新增失败');
			}
			
			if(!text){
				return null;
			}
			
			return JSON.parse(text);
		})
		.then(function (data){
			resultBox.style.display = 'block';
			
			if(!data){
				resultMsg.textContent = '新增失败，可能没有登录';
				resultMsg.style.color = 'red';
				return;
			}
			
			resultMsg.textContent = '新增成功';
			resultMsg.style.color = 'green';

			resultId.textContent = data.id != null ? data.id : '';
			resultStudentNo.textContent = data.studentNo != null ? data.studentNo : '';
			resultName.textContent = data.name != null ? data.name : '';
			resultGender.textContent = data.gender != null ? data.gender : '';
			resultGrade.textContent = data.grade != null ? data.grade : '';
			resultMajor.textContent = data.major != null ? data.major : '';

			document.getElementById('studentNo').value = '';
			document.getElementById('name').value = '';
			document.getElementById('gender').value = '';
			document.getElementById('grade').value = '';
			document.getElementById('major').value = '';
			
			
		})
		.catch(function (error) {
		    resultBox.style.display = 'block';
		    resultMsg.textContent = error.message;
		    resultMsg.style.color = 'red';

		    resultId.textContent = '';
		    resultStudentNo.textContent = '';
		    resultName.textContent = '';
		    resultGender.textContent = '';
		    resultGrade.textContent = '';
		    resultMajor.textContent = '';
		});
		
	}
	
	showAddBtn.addEventListener('click', toggleForm);
	submitAddBtn.addEventListener('click', addStudent);
	
});