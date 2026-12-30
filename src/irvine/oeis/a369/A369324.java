package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A369324 Array read by ascending antidiagonals: A(n,k) is the number of words of length n on an alphabet [k], avoiding 120 and 210, and sortable by a stack of depth 2, where k &gt;= 0.
 * @author Gregory Morse
 */
public class A369324 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A369324() {
    super(0, 0, 0, 1, (n, k) -> {
      if (n == 0) {
        return k == 0 ? Z.ZERO : Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int j = k - 2; j >= 0; j -= 2) {
        sum = sum.add(Functions.BINOMIAL.z(n + j - 1, j));
      }
      return sum.shiftLeft(n).add(k & 1);
    });
  }
}
