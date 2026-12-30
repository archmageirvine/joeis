package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A377666 Array read by ascending antidiagonals: A(n, k) = Sum_{j = 0..k} binomial(k, j) * Euler(j, 0) *(2*n)^j.
 * @author Gregory Morse
 */
public class A377666 extends BoundedLambdaArray {

  /**
   * Select the array.
   * @param centered use exp(x) rather than exp((1-n)x)
   */
  protected A377666(final boolean centered) {
    super(0, 0, 0, 1, (n, k) -> {
      // Multiply the exponential generating function by cosh(nx).
      final Z[] a = new Z[k + 1];
      for (int j = 0; j <= k; ++j) {
        Z t = centered ? Z.ONE : Z.valueOf(1L - n).pow(j);
        for (int i = 2; i <= j; i += 2) {
          t = t.subtract(Functions.BINOMIAL.z(j, i).multiply(Z.valueOf(n).pow(i)).multiply(a[j - i]));
        }
        a[j] = t;
      }
      return a[k];
    });
  }

  /** Construct the sequence. */
  public A377666() {
    this(false);
  }
}
