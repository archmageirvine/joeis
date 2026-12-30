package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A191390 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n with k horizontal segments.
 * @author Gregory Morse
 */
public class A191390 extends BoundedLambdaTable {

  private static Z count(final int n, final int k) {
    if (k == 0) {
      return (n & 1) == 0 ? Functions.CATALAN.z(n / 2) : Z.ZERO;
    }
    // Adjacent horizontal segments are separated by a nonempty Dyck path.
    Z sum = Z.ZERO;
    for (int j = k - 1; 2 * j + k <= n; ++j) {
      final Z dyck = Binomial.binomial(2 * j + 2, j - k + 1).multiply(k).divide(j + 1);
      sum = sum.add(dyck.multiply(Binomial.binomial(n - 2 * j - 1, k - 1)));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A191390() {
    super(0, 0, 1, 0, n -> (n + 2) / 3, A191390::count);
  }
}
