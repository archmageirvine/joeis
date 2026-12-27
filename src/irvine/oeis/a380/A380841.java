package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A380841 Array read by ascending antidiagonals: A(n,k) = n! * [x^n] 1/(1 - x*exp(x))^k.
 * @author Gregory Morse
 */
public class A380841 extends LambdaTriangle {

  private static Z entry(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(k + j - 1, j)
      .multiply(Functions.FALLING_FACTORIAL.z(n, j)).multiply(Z.valueOf(j).pow(n - j)));
  }

  /** Construct the sequence. */
  public A380841() {
    super(0, (n, k) -> entry(n - k, k));
  }
}
