package com.example.rcppstudyresources;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rcppstudyresources.subjectdata.SubjectDataAdapter;
import com.example.rcppstudyresources.subjectdata.SubjectDataModel;

import java.util.ArrayList;
import java.util.List;

public class SubjectDataFragment extends Fragment {
    List<SubjectDataModel> subDataItems;
    HomeActivity homeActivity;
    RecyclerView rv;
    TextView txtTitle;
    String dept = new String();
    String[] subData;

    ArrayList<SubjectDataModel> arrSubjectData;
    Intent filesIntent = null;
    String storageUrl = null;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_subject_data, container, false);
        homeActivity = (HomeActivity) getActivity();

        txtTitle = view.findViewById(R.id.txtSubjectDataCode);
        txtTitle.setText(homeActivity.subjectCodeSelected);

        rv = view.findViewById(R.id.lstSubjectData);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        arrSubjectData = new ArrayList<>();

        arrSubjectData = new ArrayList<>();


        switch (homeActivity.deptSelected) {
            case "CO":
                switch (homeActivity.semesterSelected) {
                    case "Semester I":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22001":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/LAB MANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/PREVIOUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/VIDEO LECTURE";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22102":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BSC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BSC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BSC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BSC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BSC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22003":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22101":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ENG/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ENG/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ENG/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ENG/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ENG/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;



                            case "22103":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22002":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/WPC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/WPC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/WPC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/WPC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/WPC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                        }
                        break;


                    case "Semester II":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22009":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BCC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BCC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BCC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BCC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BCC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22013":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/CPH/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/CPH/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/CPH/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/CPH/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/CPH/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22014":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/WPD/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/WPD/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/WPD/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/WPD/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/WPD/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22215":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/EEC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/EEC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/EEC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/EEC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/EEC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22224":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/AMI/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/AMI/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/AMI/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/AMI/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/AMI/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22225":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BEC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BEC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BEC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BEC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/BEC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;

                            case "22226":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/PCI/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/PCI/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/PCI/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/PCI/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/2/PCI/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester III":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22316":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/OOP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/OOP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/OOP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/OOP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/OOP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;


                            case "22317":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DSU/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DSU/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DSU/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DSU/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DSU/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22318":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/CGR/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/CGR/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/CGR/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/CGR/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/CGR/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22319":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DMS/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DMS/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DMS/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DMS/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DMS/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22320":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DTE/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DTE/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DTE/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DTE/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/3/DTE/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester IV":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22034":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/GAD/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/GAD/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/GAD/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/4/GAD/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/GAD/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22412":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/JPR/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/JPR/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/JPR/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/JPR/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/JPR/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22413":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/SEN/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/SEN/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/SEN/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/SEN/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/SEN/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22414":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/DCC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/DCC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/DCC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/DCC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/DCC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22415":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/MIC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/MIC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/4/MIC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/MIC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/4/MIC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester V":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22520":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CPP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CPP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CPP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CPP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CPP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22447":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/EST/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/EST/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/EST/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/EST/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/EST/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22516":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/OSY/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/OSY/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/OSY/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/OSY/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/OSY/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22517":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/AJP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/AJP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/AJP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/AJP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/AJP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22518":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/STE/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/STE/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/STE/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/STE/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/STE/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22519":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CSS/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CSS/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CSS/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CSS/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/5/CSS/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester VI":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22509":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MGT/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MGT/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MGT/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MGT/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MGT/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22616":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/PWP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/PWP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/PWP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/PWP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/PWP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22617":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MAD/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MAD/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MAD/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MAD/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/MAD//VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22618":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/ETI/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/ETI/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/ETI/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/ETI/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/ETI/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22619":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/WBP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/WBP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/WBP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/WBP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/6/WBP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;


                                }
                                break;

                        }
                        break;
                }
                break;
        }
        switch (homeActivity.deptSelected) {
            case "CE":
                switch (homeActivity.semesterSelected) {
                    case "Semester I":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22001":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CE/1/ICT/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/LAB MANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ICT/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22002":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22003":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                }
                                break;
                            case "22101":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CE/1/EGM/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/EGM/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }

                            case "22102":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BP/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BP/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BP/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BP/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BP/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }

                            case "22103":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/BM/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }


                            case "Semester II":
                                switch (homeActivity.subjectCodeSelected) {
                                    case "22201":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/MATHS/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/MATHS/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/MATHS/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/MATHS/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/MATHS/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }

                                    case "22202":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AS/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AS/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AS/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AS/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AS/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }

                                    case "22203":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AM/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AM/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AM/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AM/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/AM/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }

                                    case "22204":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }

                                    case "22205":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/2/CM/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }

                                        break;
                                }
                                break;

                            case "Semester III":
                                switch (homeActivity.subjectCodeSelected) {
                                    case "22301":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/AS/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/AS/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/AS/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/AS/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/AS/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;


                                    case "22302":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/HE/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/HE/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/HE/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/HE/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/HE/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22303":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/MS/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/MS/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/MS/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/MS/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/MS/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22304":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/BC/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/BC/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/BC/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/BC/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/BC/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22305":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/CT/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/CT/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/CT/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/CT/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/3/CT/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                }
                                break;

                            case "Semester IV":
                                switch (homeActivity.subjectCodeSelected) {
                                    case "22401":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/HR/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/4/HR/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/4/HR/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/4/HR/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/4/HR/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22402":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/TO/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/TO/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/TO/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/TO/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/TO/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22403":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/RB/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/RB/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/RB/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/RB/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/RB/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22404":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/GTE/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/GTE/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/GTE/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/GTE/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/GTE/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22405":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/BP/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/BP/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/BP/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/BP/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/4/BP/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                }
                                break;

                            case "Semester V":
                                switch (homeActivity.subjectCodeSelected) {
                                    case "22501":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/WR/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/WR/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/WR/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/WR/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/WR/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22502":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/DS/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/DS/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/DS/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/DS/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/DS/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22503":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/EA/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/EA/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/EA/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/EA/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/EA/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22504":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/PHE/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/PHE/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/PHE/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/PHE/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/PHE/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22505":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/RD/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/RD/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/RD/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/RD/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/5/RD/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                }


                            case "Semester VI":
                                switch (homeActivity.subjectCodeSelected) {
                                    case "22509":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MA/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MA/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MA/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MA/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MA/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;


                                    case "22601":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/CA/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/CA/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/CA/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/CA/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/CA/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22602":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/MR/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/6/MR/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/6/MR/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/6/MR/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com//CE/6/MR/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22603":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                    case "22605":
                                        switch (homeActivity.subjectFolderSelected) {
                                            case "Syllabus":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/SW/SYLLABUS";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Lab Manual":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/SW/LABMANUAL";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Notes":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/SW/NOTES";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Previous Question Papers":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/SW/PREVIOUS QUESTION PAPER";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;

                                            case "Video Lectures":
                                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/SW/VIDEO";
                                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                                filesIntent.putExtra("storageUrl", storageUrl);
                                                startActivity(filesIntent);
                                                break;
                                        }
                                        break;
                                }
                                break;

                        }
                        break;
                }
                break;
        }
        switch (homeActivity.deptSelected) {
            case "ME":
                switch (homeActivity.semesterSelected) {
                    case "Semester I":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22001":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/ICT/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/ICT/LAB MANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/ICT/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/ICT/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/ICT/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22002":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BC/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                        }
                        break;
                    case "22003":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                }
                break;
            case "22101":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/EGM/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }

            case "22102":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BP/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BP/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BP/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BP/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BP/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }

            case "22103":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/ME/1/BM/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ME/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ME/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ME/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/CO/1/ME/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }


            case "Semester II":
                switch (homeActivity.subjectCodeSelected) {
                    case "22202":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AS/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AS/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AS/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AS/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AS/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22203":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/AM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22206":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/MATHS/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.comME/2/MATHS/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/MATHS/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/MATHS/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/MATHS/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22207":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/ED/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/ED/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/ED/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/ED/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/2/ED/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                        break;
                }
                break;

            case "Semester III":
                switch (homeActivity.subjectCodeSelected) {
                    case "222306":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/SOM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/SOM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/SOM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/SOM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/SOM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;


                    case "22310":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/BEE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/BEE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/BEE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/BEE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/BEE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22337":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/TEN/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/TEN/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/TEN/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/TEN/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/TEN/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22341":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22342":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                    case "22343":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/MEM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;

            case "Semester IV":
                switch (homeActivity.subjectCodeSelected) {
                    case "22438":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/TOM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/TOM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/TOM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/TOM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/TOM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22443":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MEM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MEM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MEM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MEM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MEM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22445":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/FMM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/FMM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CME/4/FMM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/FMM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/FMM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22446":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MPR/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MPR/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CME/4/MPR/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MPR/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/MPR/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22447":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/EST/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CME/4/EST/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/EST/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/EST/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/4/EST/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;

            case "Semester V":
                switch (homeActivity.subjectCodeSelected) {
                    case "22509":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/MAN/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/MAN/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/MAN/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/MAN/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/MAN/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22562":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22563":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMPPREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22564":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EMD/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EMD/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EMD/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EMD/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EMD/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22565":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "ggs://rcpp-88e9a.appspot.com/ME/5/EPE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EPE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EPE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EPE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/EPE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                    case "22566":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PMP/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }


            case "Semester VI":
                switch (homeActivity.subjectCodeSelected) {
                    case "22652":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/ETM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/ETM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/ETM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/ETM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/ETM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;


                    case "22655":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IHP/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IHP/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IHP/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IHP/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IHP/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22656":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/AEN/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/AEN/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/AEN/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/AEN/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/AEN/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22603":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/CE/6/ET/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22657":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IEQ/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IEQ/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IEQ/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IEQ/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/6/IEQ//VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;
        }
        switch (homeActivity.deptSelected) {
            case "EE":
                switch (homeActivity.semesterSelected) {
                    case "Semester I":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22001":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ICT/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ICT/LAB MANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ICT/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ICT/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ICT/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                                break;
                            case "22002":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/WPC/SYLLABUS";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Lab Manual":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/WPC/LABMANUAL";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Notes":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/NOTES";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Previous Question Papers":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/WPC/PREVIOUS QUESTION PAPER";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;

                                    case "Video Lectures":
                                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/WPC/VIDEO";
                                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                                        filesIntent.putExtra("storageUrl", storageUrl);
                                        startActivity(filesIntent);
                                        break;
                                }
                        }
                        break;
                    case "22003":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/EGM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/EGM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/EGM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/EGM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/EGM//VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                }
                break;
            case "22101":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ENG/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ENG/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ENG/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ENG/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/ENG/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }

            case "22102":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BP/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BP/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BP/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BP/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BP/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }

            case "22103":
                switch (homeActivity.subjectFolderSelected) {
                    case "Syllabus":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BM/SYLLABUS";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Lab Manual":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BM/LABMANUAL";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Notes":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BM/NOTES";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Previous Question Papers":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BM/PREVIOUS QUESTION PAPER";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;

                    case "Video Lectures":
                        storageUrl = "gs://rcpp-88e9a.appspot.com/EE/1/BM/VIDEO";
                        filesIntent = new Intent(homeActivity, FilesActivity.class);
                        filesIntent.putExtra("storageUrl", storageUrl);
                        startActivity(filesIntent);
                        break;
                }


            case "Semester II":
                switch (homeActivity.subjectCodeSelected) {
                    case "22210":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AMI/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22211":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AS/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AS/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AS/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AS/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/AS/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22212":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/FEE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/FEE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/FEE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/FEE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/FEE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                    case "22213":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/EEL/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/EEL/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/EEL/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/EEL/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/EEL/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                    case "22214":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/BME/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/BME/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/BME/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/BME/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/2/BME/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;

            case "Semester III":
                switch (homeActivity.subjectCodeSelected) {
                    case "22324":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/ECI/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/ECI/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/ECI/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/ECI/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/ECI/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;


                    case "22325":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EEM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EEM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EEM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EEM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EEM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22326":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/FPE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/FPE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/FPE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/FPE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/FPE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22327":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EPG/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EPG/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EPG/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EPG/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EPG/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22328":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EMW/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EMW/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/3/EME/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EMW/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/3/EMW/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                }
                break;

            case "Semester IV":
                switch (homeActivity.subjectCodeSelected) {
                    case "22418":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EDC/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EDC/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EDC/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EDC/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EDC/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22419":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EPT/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EPT/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EPT/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EPT/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EPT/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22420":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/IME/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/IME/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/IME/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/IME/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/IME/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22421":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/DEM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/DEM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/DEM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/DEM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/DEM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22447":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EST/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EST/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EST/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EST/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/4/EST/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;

            case "Semester V":
                switch (homeActivity.subjectCodeSelected) {
                    case "22509":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/MAN/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/MAN/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/MAN/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/MAN/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/MAN/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22523":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/IAM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/IAM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/IAM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/IAM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/ME/5/PER/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22524":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/SAP/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/SAP/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/SAP/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/SAP/PPREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/SAP/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22525":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/ECM/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/ECM/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/ECM/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/ECM/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/ECM/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22526":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/EIA/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/EIA/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/EIA/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/EIA/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/5/EIA/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }

                        break;
                }


            case "Semester VI":
                switch (homeActivity.subjectCodeSelected) {
                    case "22625":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/MEE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/MEE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/MEE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/MEE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/MEE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;


                    case "22626":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/UEE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/UEE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/UEE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/UEE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/UEE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22627":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/EEC/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/EEC/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/EEC/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/EEC/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/EEC/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22628":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ETE/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ETE/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ETE/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ETE/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ETE/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                    case "22633":
                        switch (homeActivity.subjectFolderSelected) {
                            case "Syllabus":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ESP/SYLLABUS";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Lab Manual":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ESP/LABMANUAL";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Notes":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ESP/NOTES";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Previous Question Papers":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ESP/PREVIOUS QUESTION PAPER";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;

                            case "Video Lectures":
                                storageUrl = "gs://rcpp-88e9a.appspot.com/EE/6/ESP/VIDEO";
                                filesIntent = new Intent(homeActivity, FilesActivity.class);
                                filesIntent.putExtra("storageUrl", storageUrl);
                                startActivity(filesIntent);
                                break;
                        }
                        break;
                }
                break;


        }

        SubjectDataAdapter subjectDataAdapter = new SubjectDataAdapter(requireContext(), arrSubjectData);
        rv.setAdapter(subjectDataAdapter);

        return view;


    }
}
