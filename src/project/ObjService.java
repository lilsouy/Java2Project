
package project;

public class ObjService {
    private Service service;

    public ObjService(Service service) {
        this.service = service;
    }

    public ObjService() {
        this.service = new Service() {
            @Override
            public String book() {
               return"";
            }
        };
    }

    public void search() {
        service.SerchService(); 
    }
   
}
