package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A334777 Total number of local maxima in all permutations of 2 indistinguishable copies of 1..n.
 * @author Gregory Morse
 */
public class A334777 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mCounter.linear(mN, k).multiply(k));
    }
    return sum;
  }
}
