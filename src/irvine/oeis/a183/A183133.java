package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A183133 Number of steps to compute the n-th prime in PRIMEGAME using Kilminster's Fractran program with only nine fractions.
 * @author Gregory Morse
 */
public class A183133 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mTarget = Z.TEN;
  private Z mSteps = Z.ZERO;

  @Override
  public Z next() {
    final Z target = Z.TEN.pow(mPrimes.next().intValueExact());
    mSteps = mSteps.add(A183132.KILMINSTER.stepsTo(mTarget, target));
    mTarget = target;
    return mSteps;
  }
}
