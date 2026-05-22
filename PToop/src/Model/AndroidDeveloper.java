/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ACER
 */
public class AndroidDeveloper extends Candidate{
    public AndroidDeveloper(String name, double writing, double coding, double interview){
        super(name, "Android Dev", writing, coding, interview);
    }
    
    @Override
    public String getStatus(){
        return calculateScore() >= 85 ? "DITERIMA" : "TIDAK DITERIMA";
    }
    
}
