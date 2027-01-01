package irvine.oeis.a250;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A250743 Numerator of the harmonic mean of the first n positive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A250743 extends Sequence1 {

  private long mN = 0;
  private Q mSum = Q.ZERO;

  protected Q nextMean() {
    mSum = mSum.add(new Q(Z.ONE, Functions.FIBONACCI.z(++mN)));
    return mSum.reciprocal().multiply(mN);
  }

  @Override
  public Z next() {
    return nextMean().num();
  }
}
