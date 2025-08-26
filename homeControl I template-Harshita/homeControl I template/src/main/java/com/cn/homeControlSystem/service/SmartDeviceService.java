package com.cn.homeControlSystem.service;

import com.cn.homeControlSystem.excpetion.InvalidStatusException;
import com.cn.homeControlSystem.dto.DeviceDTO;
import com.cn.homeControlSystem.model.SmartDevice;
import com.cn.homeControlSystem.repositories.SmartDevicesRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SmartDeviceService {

    @Autowired
    SmartDevicesRepository smartDevicesRepository;

    /**
     * Fetch all device records.
     **/
    public List<SmartDevice> getAllDevices() {
        return smartDevicesRepository.findAll();
    }

    /**
     * Fetch a device record by id.
     **/
    public SmartDevice getDeviceById(Integer id) {
        return smartDevicesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    /**
     * Save a device record.
     **/
    public void addDevice(DeviceDTO deviceDTO) {
        SmartDevice device = new SmartDevice();
        device.setName(deviceDTO.getName());
        device.setStatus(deviceDTO.getStatus());
        device.setType(deviceDTO.getType());

        //addition
        device.setRoomId(deviceDTO.getRoomId());

        smartDevicesRepository.save(device);
    }

    /**
     * Update a device record's status (e.g., from "On" to "Off").
     **/
    public void updateDeviceStatus(DeviceDTO deviceDTO) {
        // SmartDevice device = smartDevicesRepository.findById(deviceDTO.getRoomId())
        // .orElseThrow(() -> new RuntimeException("Device not found"));

        // cahnge
        SmartDevice device = smartDevicesRepository.findByName(deviceDTO.getName());
        String newStatus = deviceDTO.getStatus();
        // if (!newStatus.equalsIgnoreCase("On") && !newStatus.equalsIgnoreCase("Off"))
        // {
        // throw new InvalidStatusException("Invalid status: " + newStatus);
        // }

        device.setStatus(newStatus);

        //addiiton
        device.setRoomId(device.getRoomId());
        smartDevicesRepository.save(device);
    }

    /**
     * Delete a device by id.
     **/
    public void deleteDevice(Integer id) {
        smartDevicesRepository.deleteById(id);
    }
}
