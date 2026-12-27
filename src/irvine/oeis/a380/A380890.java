package irvine.oeis.a380;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A380890 Triangle T(n,k) read by rows: the number of graphs with n nodes which are enriched cycles (necklaces) and the elements in the cycle are marked linear chains up to length k.
 * @author Gregory Morse
 */
public class A380890 extends LambdaTriangle {

  /** Construct the sequence. */
  public A380890() {
    super(1, 1, 1, A380890::necklaces);
  }

  private static int colors(final int length) {
    return (length + 1) / 2;
  }

  private static Z necklaces(final int n, final int k) {
    final Z[] words = A380886.words(n, k, A380890::colors);
    Z count = Z.ZERO;
    for (final Z div : Jaguar.factor(n).divisors()) {
      final int size = n / div.intValueExact();
      Z marked = Z.ZERO;
      // Coefficient of x*P'(x)/(1-P(x)) for the logarithmic cycle series.
      for (int j = 1; j <= Math.min(k, size); ++j) {
        marked = marked.add(words[size - j].multiply((long) j * colors(j)));
      }
      count = count.add(marked.multiply(Functions.PHI.z(div)));
    }
    return count.divide(n);
  }
}
