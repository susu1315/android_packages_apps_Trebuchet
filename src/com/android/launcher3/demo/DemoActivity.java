/*
 * Copyright (C) 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.launcher3.demo;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;

import androidx.annotation.Nullable;
import androidx.core.view.WindowCompat;

import com.android.launcher3.R;

import java.util.ArrayList;
import java.util.List;

public class DemoActivity extends Activity {

    private TextView mTitleText;
    private TextView mCounterText;
    private EditText mInputEditText;
    private Button mIncrementButton;
    private Button mDecrementButton;
    private Button mResetButton;
    private CheckBox mShowCounterCheckBox;
    private Switch mDemoSwitch;
    private SeekBar mProgressSeekBar;
    private ProgressBar mHorizontalProgressBar;
    private RadioGroup mOptionsRadioGroup;
    private ListView mDemoListView;

    private int mCounter = 0;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_demo);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setActionBar(toolbar);
        if (getActionBar() != null) {
            getActionBar().setDisplayHomeAsUpEnabled(true);
            getActionBar().setTitle(R.string.demo_activity_title);
        }
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        initViews();
        setupListeners();
        setupListView();
    }

    private void initViews() {
        mTitleText = findViewById(R.id.title_text);
        mCounterText = findViewById(R.id.counter_text);
        mInputEditText = findViewById(R.id.input_edit_text);
        mIncrementButton = findViewById(R.id.increment_button);
        mDecrementButton = findViewById(R.id.decrement_button);
        mResetButton = findViewById(R.id.reset_button);
        mShowCounterCheckBox = findViewById(R.id.show_counter_checkbox);
        mDemoSwitch = findViewById(R.id.demo_switch);
        mProgressSeekBar = findViewById(R.id.progress_seek_bar);
        mHorizontalProgressBar = findViewById(R.id.horizontal_progress_bar);
        mOptionsRadioGroup = findViewById(R.id.options_radio_group);
        mDemoListView = findViewById(R.id.demo_list_view);
    }

    private void setupListeners() {
        mIncrementButton.setOnClickListener(v -> {
            mCounter++;
            updateCounterDisplay();
            showToast(R.string.demo_incremented);
        });

        mDecrementButton.setOnClickListener(v -> {
            mCounter--;
            updateCounterDisplay();
            showToast(R.string.demo_decremented);
        });

        mResetButton.setOnClickListener(v -> {
            mCounter = 0;
            mInputEditText.setText("");
            mProgressSeekBar.setProgress(0);
            mHorizontalProgressBar.setProgress(0);
            mShowCounterCheckBox.setChecked(true);
            mDemoSwitch.setChecked(false);
            mOptionsRadioGroup.check(R.id.option_one_radio);
            updateCounterDisplay();
            showToast(R.string.demo_reset_toast);
        });

        mShowCounterCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            mCounterText.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        mDemoSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String message = isChecked ? getString(R.string.demo_switch_on)
                    : getString(R.string.demo_switch_off);
            showToast(message);
        });

        mProgressSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                mHorizontalProgressBar.setProgress(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        mOptionsRadioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            int stringId;
            if (checkedId == R.id.option_one_radio) {
                stringId = R.string.demo_option_one;
            } else if (checkedId == R.id.option_two_radio) {
                stringId = R.string.demo_option_two;
            } else {
                stringId = R.string.demo_option_three;
            }
            showToast(getString(R.string.demo_selected_format, getString(stringId)));
        });

        mInputEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                mTitleText.setText(s.length() > 0 ? s : getString(R.string.demo_title));
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void setupListView() {
        List<String> items = new ArrayList<>();
        items.add(getString(R.string.demo_list_item_1));
        items.add(getString(R.string.demo_list_item_2));
        items.add(getString(R.string.demo_list_item_3));
        items.add(getString(R.string.demo_list_item_4));
        items.add(getString(R.string.demo_list_item_5));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );
        mDemoListView.setAdapter(adapter);

        mDemoListView.setOnItemClickListener((parent, view, position, id) -> {
            String item = (String) parent.getItemAtPosition(position);
            showToast(getString(R.string.demo_clicked_format, item));
        });
    }

    private void updateCounterDisplay() {
        mCounterText.setText(getString(R.string.demo_counter_format, mCounter));
    }

    private void showToast(int resId) {
        Toast.makeText(this, resId, Toast.LENGTH_SHORT).show();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
