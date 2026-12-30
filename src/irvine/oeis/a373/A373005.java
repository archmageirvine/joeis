package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A373005 Array read by ascending antidiagonals: A(n,k) is the maximum possible cardinality of a set of points of diameter at most k-1 in {0,1}^n.
 * @author Gregory Morse
 */
public class A373005 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A373005() {
    super(0, 0, 0, 1, (n, k) -> {
      // On the zero-dimensional boundary use the published binomial convention.
      if (n == 0) {
        return k == 0 ? Z.ONE : Z.valueOf(2 - Math.abs(2 - k % 4));
      }
      if (k == 0) {
        return Z.ZERO;
      }
      final int m = n - 1 + (k & 1);
      Z sum = Z.ZERO;
      for (int j = 0; j <= Math.min(m, (k - 1) / 2); ++j) {
        sum = sum.add(Functions.BINOMIAL.z(m, j));
      }
      return (k & 1) == 0 ? sum.multiply2() : sum;
    });
  }
}
