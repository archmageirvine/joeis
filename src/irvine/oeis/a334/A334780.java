package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A334780 Total number of local maxima in all permutations of 2 indistinguishable copies of 1..n arranged in a circle.
 * @author Gregory Morse
 */
public class A334780 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mCounter.circular(mN, k).multiply(k));
    }
    return sum;
  }
}
