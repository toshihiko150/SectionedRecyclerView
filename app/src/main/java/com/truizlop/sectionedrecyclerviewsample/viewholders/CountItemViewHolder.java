/*
 * Copyright (C) 2015 Tomás Ruiz-López.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.truizlop.sectionedrecyclerviewsample.viewholders;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.truizlop.sectionedrecyclerviewsample.databinding.ViewCountItemBinding;

/**
 * Created by tomas on 15/07/15.
 */
public class CountItemViewHolder extends RecyclerView.ViewHolder {
    private ViewCountItemBinding binding;
    private TextView textView;
    private View containerView;

    public CountItemViewHolder(View itemView) {
        super(itemView);
        binding = ViewCountItemBinding.bind(itemView);
        textView = binding.title;
        containerView = binding.container;
    }

    public void render(String text, int color){
        textView.setText(text);
        containerView.setBackgroundColor(color);
    }
}
