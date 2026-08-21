package info.androidhive.recyclerviewsearch;

import android.app.Dialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.button.MaterialButton;

public class ElementDialogFragment extends DialogFragment {

    public static ElementDialogFragment newInstance() {
        return new ElementDialogFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(STYLE_NO_TITLE, R.style.ElementDialogTheme);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_element, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialButton displayButton = view.findViewById(R.id.button_display);
        MaterialButton calculateButton = view.findViewById(R.id.button_calculate);
        MaterialButton okButton = view.findViewById(R.id.button_ok);
        MaterialButton cancelButton = view.findViewById(R.id.button_cancel);

        displayButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(requireContext(), R.string.display_viewpoint, Toast.LENGTH_SHORT).show();
            }
        });
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(requireContext(), R.string.calculate_calibration_points, Toast.LENGTH_SHORT).show();
            }
        });
        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }

        Window window = dialog.getWindow();
        window.setBackgroundDrawableResource(android.R.color.transparent);

        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int width = Math.round(300 * metrics.density);
        int height = Math.round(metrics.heightPixels * 0.85f);
        window.setLayout(width, height);
    }
}
