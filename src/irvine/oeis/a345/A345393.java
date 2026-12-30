package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A345393 Array read by ascending antidiagonals: A(n, k) = n!*[x^(n-1)] Li(-k, 1 - exp(-4*x))/(4*x*cosh(x)), where Li(n, z) is the polylogarithm function.
 * @author Gregory Morse
 */
public class A345393 extends BoundedLambdaArray {

  /**
   * Select the array.
   * @param sinh use the hyperbolic sine denominator
   */
  protected A345393(final boolean sinh) {
    super(0, 0, 0, 1, (n, k) -> {
      // Expand Li(-k,1-exp(-4x))/(exp(4x)-1) in powers of exp(4x).
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        final Z t = Z.valueOf(4L * j + 3).pow(n).signedAdd(sinh, Z.valueOf(4L * j + 1).pow(n));
        sum = sum.signedAdd(((k - j) & 1) == 0, t.multiply(Functions.FACTORIAL.z(j)).multiply(Functions.STIRLING2.z(k, j)));
      }
      return sum.divide2();
    });
  }

  /** Construct the sequence. */
  public A345393() {
    this(false);
  }
}
