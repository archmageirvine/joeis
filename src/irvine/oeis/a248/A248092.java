package irvine.oeis.a248;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A248092 Triangle read by rows: T(n,k) is the largest inversion number of the n-permutations having k cycles.
 * @author Gregory Morse
 */
public class A248092 extends LambdaTriangle {

  /** Construct the sequence. */
  public A248092() {
    super(1, 1, 1, (n, k) -> {
      final int m = (n + 1) / 2;
      return Binomial.binomial(n, 2).subtract(k <= m ? Z.valueOf(m - k) : Binomial.binomial(2L * k - n, 2));
    });
  }
}
