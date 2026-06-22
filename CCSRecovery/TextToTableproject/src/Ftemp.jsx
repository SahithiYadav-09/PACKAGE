import { useState } from "react";
import axios from "axios";
//import {Temp } from "./temp";


/*

const handleFileChange = (e) => {
    const file = e.target.files[0];
    console.log(file);
  };*/

function FunTemp()
{
const[file ,setFile] = useState(null);
  const[message, setMessage] = useState("");
  const handleFileChange =(e) => 
    {
      setFile(e.target.files[0]);
    };

    const handleUpload = async() =>
    {
      if(!file)
      {
        setMessage("Please select a file first.");
        return;
      }

      const formData= new FormData();
      formData.append("file",file);
      

      try 
      {
        const response = await axios.post(
          "hhtp://localhost:8080/emp/upload",formData,
          {
            headers:{"Content-Type" : "multipart/form-data"},
          }
        );
        setMessage(response.data);
      }
      catch(error)
      {
        console.error(error);
        setMessage("error uploading file.");
      }
    };





return (
   <div className="container mt-5 p-4 bg-light border rounded">
        <h1 className="text-primary mb-4">CCS Recovery</h1>
        <br />

    <><div className='mb-3'>
        <label>Upload your file </label>

    </div>
    
    <br />
    <br /><input type="file" placeholder="Ulpoad your text file here"  onChange={handleFileChange} />
    <br />
<br />
<br />
<br />
<br />
    <button type="submit" className="btn btn-primary" onClick={handleUpload}>Submit</button></>
        {message && <p className="mt-3">{message}</p>}
</div>
);




          
 
}

export default FunTemp;
            