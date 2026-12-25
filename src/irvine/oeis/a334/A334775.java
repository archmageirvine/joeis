package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A334775 Number of permutations of 2 indistinguishable copies of 1..n with exactly n local maxima.
 * @author Gregory Morse
 */
public class A334775 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mCounter.linear(mN, mN);
  }
}
