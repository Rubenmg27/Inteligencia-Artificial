package aima.core.environment.Canibales;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import aima.core.agent.Action;
import aima.core.agent.impl.DynamicAction;
import aima.core.environment.Canibales.CanibalesBoard;
import aima.core.util.datastructure.XYLocation;

public class CanibalesBoard {

	public static Action Move2C = new DynamicAction("M2C");

	public static Action Move1C = new DynamicAction("M1C");

	public static Action Move2M = new DynamicAction("M2M");

	public static Action Move1M = new DynamicAction("M1M");
	
	public static Action Move1M1C = new DynamicAction("M1M1C");

	private int[] state;

	//
	// PUBLIC METHODS
	//

	public CanibalesBoard() {
		state = new int[] { 3, 3, 0, 0, 0};
	}

	public CanibalesBoard(int[] state) {
		this.state = new int[state.length];
		System.arraycopy(state, 0, this.state, 0, state.length);
	}

	public CanibalesBoard(CanibalesBoard copyBoard) {
		this(copyBoard.getState());
	}

	public int[] getState() {
		return state;
	}

	public int getCanIzq() {
		return state[1];
	}
	
	public int getMisIzq() {
		return state[0];
	}
	
	public void move2C() {
		int bote=state[2];
		int canibalesi=state[1];
		int canibalesd=state[4];
		if(bote==0) {
			state[1]=canibalesi-2;
			state[4]=canibalesd+2;
			state[2]=1;
		}
		else {
			state[4]=canibalesd-2;
			state[1]=canibalesi+2;
			state[2]=0;
		}
	}

	public void  move1C() {
		int bote=state[2];
		int canibalesi=state[1];
		int canibalesd=state[4];
		if(bote==0) {
			state[1]=canibalesi-1;
			state[4]=canibalesd+1;
			state[2]=1;
		}
		else {
			state[4]=canibalesd-1;
			state[1]=canibalesi+1;
			state[2]=0;
		}
	}

	public void move2M() {
		int bote=state[2];
		int misionerosi=state[0];
		int misionerosd=state[3];
		if(bote==0) {
			state[3]= misionerosd+2;
			state[0]=misionerosi-2;
			state[2]=1;
		}
		else {
			state[3]=misionerosd-2;
			state[0]=misionerosi+2;
			state[2]=0;
		}

	}


	
	
	public void move1M() {
		int bote=state[2];
		int misionerosi=state[0];
		int misionerosd=state[3];
		if(bote=='i') {
			state[3]=misionerosd+1;
			state[0]=misionerosi-1;
			state[2]=1;
		}
		else {
			state[3]=misionerosd-1;
			state[0]=misionerosi+1;
			state[2]=0;
		}
	}
	
	
	public void move1M1C() {
		int bote=state[2];
		int misionerosi=state[0];
		int misionerosd=state[3];
		int canibalesi=state[1];
		int canibalesd=state[4];
		if(bote==0) {
			state[3]=misionerosd+1;
			state[0]=misionerosi-1;
			state[1]=canibalesi-1;
			state[4]=canibalesd+1;
			state[2]=1;
		}
		else {
			state[3]=misionerosd-1;
			state[0]=misionerosi+1;
			state[4]=canibalesd-1;
			state[1]=canibalesi+1;
			state[2]=0;
		}
	}


	public boolean canMoveGap(Action where) {
		boolean puedo=true;
		int bote=state[2];
		int misionerosi=state[0];
		int misionerosd=state[3];
		int canibalesi=state[1];
		int canibalesd=state[4];
		if(where.equals(Move2C)) {
			if(bote==0) {
				if(canibalesi>=2 && (canibalesd+2<=misionerosd || misionerosd==0)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
			else {
				if(canibalesd>=2 && (canibalesi+2<=misionerosi || misionerosi==0)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
		}
		else if(where.equals(Move1C)) {
			if(bote==0) {
				if(canibalesi>=1 && (canibalesd+1<=misionerosd || misionerosd==0)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
			else {
				if(canibalesd>=1 && (canibalesi+1<=misionerosi || misionerosi==0)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
		}
		else if(where.equals(Move2M)) {
			if(bote==0) {
				if( misionerosi>=2 && ((misionerosi-2>=canibalesi || misionerosi-2==0) && misionerosd+2>=canibalesd) ) {
					puedo=true;  
				}
				else{
					puedo=false;
				}
			}
			else {
				if(misionerosd>=2 && ((misionerosd-2>=canibalesd || misionerosd-2==0) && misionerosi-2>=canibalesi)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
		}
		else if(where.equals(Move1M)) {
			if(bote==0) {
				if(misionerosi>=1 && ((misionerosi-1>=canibalesi || misionerosi-1==0) && misionerosd+1>=canibalesd)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
			else {
				if(misionerosd>=1 && ((misionerosd-1>=canibalesd || misionerosd-1==0) && misionerosi+1>=canibalesi)) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
		}
		else if(where.equals(Move1M1C)) {
			if(bote==0) {
				if( canibalesi>=1 && misionerosi>=1 && misionerosd>=canibalesd) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
			else {
				if(canibalesd>=1 && misionerosd>=1 && misionerosi>=canibalesi) {
					puedo=true;
				}
				else{
					puedo=false;
				}
			}
		}
		return puedo;
	}

	@Override
	public boolean equals(Object o) {

		if (this == o) {
			return true;
		}
		if ((o == null) || (getClass() != o.getClass())) {
			return false;
		}
		CanibalesBoard aBoard = (CanibalesBoard) o;

		return Arrays.equals(state,aBoard.state);
	}

	@Override
	public int hashCode() {
		final int prime=31;
		int result = 1;
		result=prime * result + Arrays.hashCode(state);
		return result;
	}

	@Override
	public String toString() {
		String retVal="RIBERA-IZQ ";
		if(state[0]==0) {
			retVal=retVal+"      ";
		}
		if(state[0]==1) {
			retVal=retVal+"M     ";
		}
		if(state[0]==2) {
			retVal=retVal+"M M   ";
		}
		if(state[0]==3) {
			retVal=retVal+"M M M ";
		}
		if(state[1]==0) {
			retVal=retVal+"      ";
		}
		if(state[1]==1) {
			retVal=retVal+"C     ";
		}
		if(state[1]==2) {
			retVal=retVal+"C C   ";
		}
		if(state[1]==3) {
			retVal=retVal+"C C C ";
		}
		if(state[2]==0) {
			retVal=retVal+"BOTE --RIO--      ";
		}
		else {
			retVal=retVal+"     --RIO-- BOTE ";
		}
		if(state[3]==0) {
			retVal=retVal+"      ";
		}
		if(state[3]==1) {
			retVal=retVal+"M     ";
		}
		if(state[3]==2) {
			retVal=retVal+"M M   ";
		}
		if(state[3]==3) {
			retVal=retVal+"M M M ";
		}
		if(state[4]==0) {
			retVal=retVal+"      ";
		}
		if(state[4]==1) {
			retVal=retVal+"C     ";
		}
		if(state[4]==2) {
			retVal=retVal+"C C   ";
		}
		if(state[4]==3) {
			retVal=retVal+"C C C ";
		}
		retVal=retVal+"RIBERA-DCH";
		return retVal;
	}
}
	//
	// PRIVATE METHODS
	//
