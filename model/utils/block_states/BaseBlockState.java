package com.mygdx.game.model.utils.block_states;

import com.mygdx.game.model.entity.Block;
import com.mygdx.game.interfaces.IState;

public abstract class BaseBlockState implements IState {
    protected Block block;

    public BaseBlockState(Block block){
        this.block = block;
    }

    @Override
    public abstract void turn();
}
