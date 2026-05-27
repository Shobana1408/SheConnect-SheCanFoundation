package com.sheconnect.dao;

import com.sheconnect.model.SupportRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RequestDAO {

    public boolean saveRequest(SupportRequest request) {
        boolean isSaved = false;

        String sql = "INSERT INTO support_requests "
                + "(reference_id, name, email, phone, category, message, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, request.getReferenceId());
            preparedStatement.setString(2, request.getName());
            preparedStatement.setString(3, request.getEmail());
            preparedStatement.setString(4, request.getPhone());
            preparedStatement.setString(5, request.getCategory());
            preparedStatement.setString(6, request.getMessage());
            preparedStatement.setString(7, request.getStatus());

            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                isSaved = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSaved;
    }

    public List<SupportRequest> getAllRequests(String category, String status) {
        List<SupportRequest> requestList = new ArrayList<>();

        StringBuilder sql = new StringBuilder("SELECT * FROM support_requests WHERE 1=1");

        if (category != null && !category.trim().isEmpty() && !category.equals("All")) {
            sql.append(" AND category = ?");
        }

        if (status != null && !status.trim().isEmpty() && !status.equals("All")) {
            sql.append(" AND status = ?");
        }

        sql.append(" ORDER BY submitted_at DESC");

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql.toString())) {

            int index = 1;

            if (category != null && !category.trim().isEmpty() && !category.equals("All")) {
                preparedStatement.setString(index++, category);
            }

            if (status != null && !status.trim().isEmpty() && !status.equals("All")) {
                preparedStatement.setString(index++, status);
            }

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                SupportRequest request = new SupportRequest();

                request.setId(resultSet.getInt("id"));
                request.setReferenceId(resultSet.getString("reference_id"));
                request.setName(resultSet.getString("name"));
                request.setEmail(resultSet.getString("email"));
                request.setPhone(resultSet.getString("phone"));
                request.setCategory(resultSet.getString("category"));
                request.setMessage(resultSet.getString("message"));
                request.setStatus(resultSet.getString("status"));
                request.setSubmittedAt(resultSet.getTimestamp("submitted_at"));

                requestList.add(request);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requestList;
    }

    public boolean updateRequestStatus(int id, String status) {
        boolean isUpdated = false;

        String sql = "UPDATE support_requests SET status = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, status);
            preparedStatement.setInt(2, id);

            int rowsUpdated = preparedStatement.executeUpdate();

            if (rowsUpdated > 0) {
                isUpdated = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isUpdated;
    }

    public SupportRequest trackRequest(String referenceId, String email) {
        SupportRequest request = null;

        String sql = "SELECT * FROM support_requests WHERE reference_id = ? AND email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, referenceId);
            preparedStatement.setString(2, email);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                request = new SupportRequest();

                request.setId(resultSet.getInt("id"));
                request.setReferenceId(resultSet.getString("reference_id"));
                request.setName(resultSet.getString("name"));
                request.setEmail(resultSet.getString("email"));
                request.setPhone(resultSet.getString("phone"));
                request.setCategory(resultSet.getString("category"));
                request.setMessage(resultSet.getString("message"));
                request.setStatus(resultSet.getString("status"));
                request.setSubmittedAt(resultSet.getTimestamp("submitted_at"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return request;
    }
}