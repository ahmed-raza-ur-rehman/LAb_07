package com.example.lab_07;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class DepartmentAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Department> departments;
    private LayoutInflater inflater;

    public DepartmentAdapter(Context context, ArrayList<Department> departments) {
        this.context = context;
        this.departments = departments;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return departments.size();
    }

    @Override
    public Object getItem(int position) {
        return departments.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item, parent, false);
            holder = new ViewHolder();
            holder.imgDepartment = convertView.findViewById(R.id.imgDepartment);
            holder.tvDepartmentName = convertView.findViewById(R.id.tvDepartmentName);
            holder.tvDepartmentDesc = convertView.findViewById(R.id.tvDepartmentDesc);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Department department = departments.get(position);

        holder.imgDepartment.setImageResource(department.getIconResId());
        holder.tvDepartmentName.setText(department.getName());
        holder.tvDepartmentDesc.setText(department.getDescription());

        return convertView;
    }

    static class ViewHolder {
        ImageView imgDepartment;
        TextView tvDepartmentName;
        TextView tvDepartmentDesc;
    }
}
