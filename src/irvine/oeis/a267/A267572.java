package irvine.oeis.a267;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FractranProgram;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A267572 Number of steps J. H. Conway's Fractran program needs to calculate the n-th prime when starting from 2^n.
 * @author Gregory Morse
 */
public class A267572 extends Sequence1 {

  // The R. K. Guy version differs in its last three fractions from A007542.
  static final FractranProgram PRIMEGAME = new FractranProgram(
    new Q(17, 91), new Q(78, 85), new Q(19, 51), new Q(23, 38), new Q(29, 33),
    new Q(77, 29), new Q(95, 23), new Q(77, 19), new Q(1, 17), new Q(11, 13),
    new Q(13, 11), new Q(15, 14), new Q(15, 2), new Q(55));
  private final A000040 mPrimes = new A000040();
  private int mN = 0;

  @Override
  public Z next() {
    final Z start = Z.ONE.shiftLeft(++mN);
    final Z target = Z.ONE.shiftLeft(mPrimes.next().intValueExact());
    return PRIMEGAME.stepsTo(start, target);
  }
}
