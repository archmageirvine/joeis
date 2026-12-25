package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A379821 Array read by ascending antidiagonals: A(n, k) = (-1)^(n + k) * Sum_{j=0..k} (j!)^2 * Stirling1(n, j) * Stirling1(k, j).
 * @author Gregory Morse
 */
public class A379821 extends LambdaArray {

  /** Construct the sequence. */
  public A379821() {
    super(0, 0, 0, 1, A379821::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= Math.min(n, k); ++j) {
      sum = sum.add(Functions.FACTORIAL.z(j).square()
        .multiply(Functions.STIRLING1.z(n, j)).multiply(Functions.STIRLING1.z(k, j)));
    }
    return ((n + k) & 1) == 0 ? sum : sum.negate();
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : entry(Math.toIntExact(n), Math.toIntExact(k));
  }
}
