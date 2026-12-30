package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A375694 Number A(n,k) of multiset permutations of {{1}^k, {2}^k, ..., {n}^k} with no fixed k-tuple {j}^k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A375694 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A375694() {
    super(0, 0, 0, -1);
  }

  /**
   * Count permutations of n blocks of k identical letters with no fixed block.
   * @param n number of blocks
   * @param k block size
   * @return number of arrangements
   */
  public static Z count(final int n, final int k) {
    final Z f = Functions.FACTORIAL.z(k);
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      final Z arrangements = Functions.FACTORIAL.z((long) j * k).divide(f.pow(j));
      sum = sum.signedAdd(((n - j) & 1) == 0, Binomial.binomial(n, j).multiply(arrangements));
    }
    return sum;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return count(n, k);
  }
}
