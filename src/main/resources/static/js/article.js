//수정버튼
const modifyButton = document.querySelector("#modify-btn")
if(modifyButton){
    modifyButton.addEventListener('click',evt => {
        //자바스크립트의 queryString에서 id 를 추출
        //http://localhost:8733/new-article?id=1
        let params = new URLSearchParams(location.search)
        let id = params.get('id')
        fetch(`/api/articles/${id}`,
            {
                method : 'PUT',
                headers : {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({
                    title : document.querySelector("#title").value,
                    content:document.querySelector("#content").value
                })
            }) //fetch
            .then(response =>response.json())
            .then(result=>{
                alert(`${result.id} 번 수정완료`);
                location.replace(`/articles/${id}`);
            })
            // .then(()=>{
            //     alert('수정완료')
            //     location.replace(`/articles/${id}`);
            // })
    })//
}
//삭제버튼
const deleteButton = document.querySelector("#delete-btn")
if(deleteButton){
    deleteButton.addEventListener('click', evt => {
        let id = document.querySelector("#article-id").value;
        fetch(`/api/articles/${id}`,
            {method : 'DELETE'})  //fetch
            .then(()=>{
                alert('삭제완료')
                location.replace('/articles');
            })
    })
}
//등록버튼
const createButton = document.querySelector("#create-btn");
if(createButton){
    createButton.addEventListener('click',evt =>{
       fetch('/api/articles',
           {
              method : 'POST',
              headers : {
                   "Content-Type": "application/json",
              },
              body : JSON.stringify({
                  title : document.querySelector("#title").value,
                  content:document.querySelector("#content").value
              })
           }) //fetch
           .then(()=>{
              alert("등록완료")
              location.replace('/articles')
           })
    }) //addEvent
}//createButton