package com.operatoroverloaded.hotel.stores.roomtypestore;

import java.util.ArrayList;

import com.operatoroverloaded.hotel.models.RoomType;

// import com.operatoroverloaded.hotel.models.RoomType;

public class InMemoryRoomTypeStore extends RoomTypeStore {
    private ArrayList<RoomType> roomTypes = new ArrayList<>();
    private static InMemoryRoomTypeStore instance = new InMemoryRoomTypeStore();

    static {
        System.loadLibrary("RoomTypeCPP");
    }

    public static InMemoryRoomTypeStore getInstance() {
        return instance;
    }
    
    public void addRoomType(RoomType roomType) {
        roomTypes.add(roomType);
    }

    public ArrayList<RoomType> getRoomTypes() {
        return new ArrayList<>(roomTypes);
    }
    
    public  RoomType deleteRoomType(String roomTypeId){
        RoomType roomType = null;
        for(RoomType r: roomTypes){
            if(r.getRoomTypeId().equals(roomTypeId)){
                roomType = r;
                roomTypes.remove(r);
                break;
            }
        }
        return roomType;
    }
    
    public  void updateRoomType(String roomTypeId, RoomType roomType){
        for(RoomType r: roomTypes){
            if(r.getRoomTypeId().equals(roomTypeId)){
                r.setRoomTypeName(roomType.getRoomTypeName());
                r.setTariff(roomType.getTariff());
                r.setAmenities(roomType.getAmenities());
                break;
            }
        }
    }
    
    public  RoomType findRoomType(String roomTypeId){
        // ⚡ Bolt: Removed blocking System.err.println logging from inner loop to prevent performance degradation and excess I/O operations
        for(RoomType r: roomTypes){
            if(r.getRoomTypeId().equals(roomTypeId)){
                return r;
            }
        }
        return null;
    }
    
    public native void saveToFile();
    public native void loadFromFile();

    @Override
    public void save() {
        saveToFile();
    }

    @Override
    public void load() {
        loadFromFile();
    }

    @Override
    public String toString(){
        // ⚡ Bolt: Replaced string concatenation with StringBuilder inside loop to avoid unnecessary object allocation and improve execution time
        StringBuilder result = new StringBuilder();
        for(RoomType type: roomTypes){
            result.append(type);
        }
        return result.toString();
    }
}