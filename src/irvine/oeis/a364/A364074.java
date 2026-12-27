package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A364074 Array read by ascending antidiagonals: A(m, n) = Sum_{i=0..n} Sum_{d=0..n-i} binomial(n, d)*StirlingS2(n-d, i)*(m^(m-1) - 1)^(n-d-i).
 * @author Gregory Morse
 */
public class A364074 extends LambdaTriangle {

  private static Z entry(final int m, final int n) {
    final Z b = Z.valueOf(m).pow(m - 1).subtract(1);
    return Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(n, j).multiply(
      Integers.SINGLETON.sum(0, j, i -> Functions.STIRLING2.z(j, i).multiply(b.pow(j - i)))));
  }

  /** Construct the sequence. */
  public A364074() {
    super(2, (n, k) -> entry(n - k + 3, k));
  }
}
