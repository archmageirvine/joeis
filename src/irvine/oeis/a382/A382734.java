package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A382734 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] 1 / (exp(x) + exp(y) - exp(x+y))^2.
 * @author Gregory Morse
 */
public class A382734 extends LambdaTriangle {

  /**
   * Construct the array for a given exponent.
   * @param power exponent of the denominator
   */
  protected A382734(final int power) {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= Math.min(k, n - k); ++j) {
        final Z weight = Functions.FACTORIAL.z(j).square().multiply(Binomial.binomial(j + power - 1, j));
        sum = sum.add(weight.multiply(Functions.STIRLING2.z(k, j)).multiply(Functions.STIRLING2.z(n - k, j)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A382734() {
    this(2);
  }
}
