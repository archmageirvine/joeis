package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A334779 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly n local maxima.
 * @author Gregory Morse
 */
public class A334779 extends Sequence0 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounter.circular(mN, mN);
  }
}
