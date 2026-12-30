package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A349934 Array read by ascending antidiagonals: A(n, s) is the n-th s-Catalan number.
 * @author Gregory Morse
 */
public class A349934 extends BoundedLambdaArray {

  /**
   * Select the array.
   * @param spin use spin k/2
   */
  protected A349934(final boolean spin) {
    super(1, 1, 1, 1, (n, k) -> {
      // Central difference of (1+x+...+x^k)^m by inclusion-exclusion.
      final long m = spin ? n + 1L : 2L * n;
      if ((m * k & 1) != 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (long j = 0, d = m * k / 2; d >= 0; ++j, d -= k + 1L) {
        sum = sum.signedAdd((j & 1) == 0, Functions.BINOMIAL.z(m, j).multiply(Functions.BINOMIAL.z(d + m - 2, m - 2)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A349934() {
    this(false);
  }
}
