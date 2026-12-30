package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a145.A145877;

/**
 * A224245 Number of n-permutations in which there is a unique smallest cycle.
 * @author Gregory Morse
 */
public class A224245 extends Sequence1 {

  private final A145877 mPermutations = new A145877();
  private int mN = 0;

  protected Z choices(final int n, final int k) {
    return Functions.FALLING_FACTORIAL.z(n, k).divide(k);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(choices(mN, k).multiply(mPermutations.atLeast(mN - k, k + 1)));
    }
    return sum;
  }
}
