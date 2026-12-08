package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A245191 Successive states of one-sided one-dimensional cellular automaton using Rule 90, starting with a single ON cell, converted to decimal.
 * @author Gregory Morse
 */
public class A245191 extends Sequence0 {

  private Z mState = Z.ONE;

  @Override
  public Z next() {
    final Z state = mState;
    mState = state.divide2().xor(state.multiply2());
    return state;
  }
}
