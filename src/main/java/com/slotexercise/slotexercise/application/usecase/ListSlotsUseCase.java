package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.SlotState;

import java.util.List;

public interface ListSlotsUseCase {

    List<Slot> listSlots();
    List<Slot> listSlotWithState(SlotState state);
}
