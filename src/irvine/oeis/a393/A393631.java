package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.ca.Code10Automaton;

/**
 * A393631 Triangle read by rows giving successive states of the Code 10 1-D cellular automaton when started from a single ON cell.
 * @author Gregory Morse
 */
public class A393631 extends Code10Automaton {
  private int mBit = 0;

  @Override
  public Z next() {
    if (mBit < 0) {
      step();
      mBit = generation() * 4;
    }
    return row().testBit(mBit--) ? Z.ONE : Z.ZERO;
  }
}
