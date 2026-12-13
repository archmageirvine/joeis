package irvine.oeis.a183;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FractranProgram;
import irvine.oeis.Sequence1;

/**
 * A183132 Successive integers produced by Conway's PRIMEGAME using Kilminster's Fractran program with only nine fractions.
 * @author Gregory Morse
 */
public class A183132 extends Sequence1 {

  static final FractranProgram KILMINSTER = new FractranProgram(
    new Q(3, 11), new Q(847, 45), new Q(143, 6), new Q(7, 3), new Q(10, 91),
    new Q(3, 7), new Q(36, 325), new Q(1, 2), new Q(36, 5));
  private Z mState = Z.TEN;

  @Override
  public Z next() {
    final Z previous = mState;
    mState = KILMINSTER.step(mState);
    return previous;
  }
}
