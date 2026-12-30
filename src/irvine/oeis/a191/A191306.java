package irvine.oeis.a191;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A191306 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths (i.e., Motzkin paths with no (1,0) steps at positive heights) of length n having height of first peak equal to k.
 * @author Gregory Morse
 */
public class A191306 extends BoundedLambdaTable {

  private static Z count(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    Z tails = Z.ZERO;
    int i = 0;
    for (int j = n / 2; j >= k; --j) {
      // Horizontal prefix, first primitive arch of semilength j, arbitrary suffix.
      final int left = n - 2 * j;
      while (i <= left) {
        tails = tails.add(Binomial.binomial(i, i / 2));
        ++i;
      }
      final Z arches = j == 1 ? Z.ONE : Binomial.binomial(2 * j - k - 1, j - k).multiply(k - 1).divide(2 * j - k - 1);
      sum = sum.add(arches.multiply(tails));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A191306() {
    super(0, 0, 1, 0, n -> n / 2, A191306::count);
  }
}
