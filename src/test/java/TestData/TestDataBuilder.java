package TestData;

import Pojo.AddPlace;
import Pojo.DeletePlace;
import Pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuilder {

    public AddPlace addPlacePayload() {

        AddPlace addPlace = new AddPlace();
        addPlace.setAccuracy(50);
        addPlace.setAddress("29, side layout, cohen");
        addPlace.setLanguage("English");
        addPlace.setPhone_number("9879879876");
        addPlace.setWebsite("https://www.demo.com");
        addPlace.setName("John");

        List<String> myList = new ArrayList<String>();
        myList.add("Jane Doe");
        myList.add("shop");
        addPlace.setTypes(myList);

        Location loc = new Location();
        loc.setLat(28.9797);
        loc.setLng(72.6766);
        addPlace.setLocation(loc);

        return addPlace;
    }

    public AddPlace addPlacePayloadUserSpecificData(String name, String language, String address) {

        AddPlace addPlace = new AddPlace();
        addPlace.setAccuracy(50);
        addPlace.setAddress(address);
        addPlace.setLanguage(language);
        addPlace.setPhone_number("9879879876");
        addPlace.setWebsite("https://www.demo.com");
        addPlace.setName(name);

        List<String> myList = new ArrayList<String>();
        myList.add("Jane Doe");
        myList.add("shop");
        addPlace.setTypes(myList);

        Location loc = new Location();
        loc.setLat(28.9797);
        loc.setLng(72.6766);
        addPlace.setLocation(loc);

        return addPlace;
    }

    public DeletePlace deletePlaceAPIPayload(String placeId) {

        DeletePlace deletePlace = new DeletePlace();
        deletePlace.setPlace_id(placeId);

        return deletePlace;
    }
}
