package com.smarttransit.service;

import com.smarttransit.model.StopReport;
import com.smarttransit.model.Trip;
import com.smarttransit.model.TripStatus;
import com.smarttransit.repository.StopReportRepository;
import com.smarttransit.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StopReportService {

    @Autowired
    private StopReportRepository stopReportRepository;

    @Autowired
    private TripRepository tripRepository;

    // E1: a stop report can only be written for an ARRIVED trip
    public String save(UUID tripId, StopReport report) {
        Optional<Trip> trip = tripRepository.findById(tripId);
        if (trip.isEmpty()) {
            return "The trip with that id does not exist";
        }
        if (trip.get().getStatus() != TripStatus.ARRIVED) {
            return "Stop reports are only for ARRIVED trips";
        }
        report.setReportedDate(LocalDate.now());
        report.setTrip(trip.get());
        stopReportRepository.save(report);
        return "Stop report saved successfully";
    }

    public List<StopReport> getAll() {
        return stopReportRepository.findAll();
    }

    // E2
    public List<StopReport> getByCommuter(String cardNumber) {
        return stopReportRepository.findReportsOfCommuter(cardNumber);
    }

    // E3
    public String delete(UUID id) {
        if (!stopReportRepository.existsById(id)) {
            return "The stop report with that id does not exist";
        }
        stopReportRepository.deleteById(id);
        return "Stop report deleted successfully";
    }
}