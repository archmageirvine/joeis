package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A382835 Array read by ascending antidiagonals: A(n,k) = (6*n + 1)*(12*n + 1)*Product_{i=1..k-2} (9*2^i*n + 1) with k &gt;= 2.
 * @author Gregory Morse
 */
public class A382835 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A382835() {
    super(0, 0, 2, 1, (n, k) -> {
      // The product in the Mathematica program starts at i = 1.
      Z t = Z.valueOf(6L * n + 1).multiply(12L * n + 1);
      for (int i = 1; i <= k - 2; ++i) {
        t = t.multiply(Z.valueOf(9L * n).shiftLeft(i).add(1));
      }
      return t;
    });
  }
}
