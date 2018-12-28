package com.mygdx.game.model.utils.pill_states;

import com.mygdx.game.model.entity.Pill;
import com.mygdx.game.interfaces.IState;

public abstract class PillState implements IState {
    protected Pill pill;

    public PillState(Pill pill){
        this.pill = pill;
    }

    @Override
    public abstract void turn();
}
