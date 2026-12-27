package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;
import java.util.function.IntUnaryOperator;

/**
 * A380886 Triangle T(n,k), 1&lt;=k&lt;=n: column k are the coefficients of the INVERT transform of Sum_{i=1..k} i*x^i.
 * @author Gregory Morse
 */
public class A380886 extends LambdaTriangle {

  /** Construct the sequence. */
  public A380886() {
    super(1, 1, 1, (n, k) -> words(n, k, j -> j)[n]);
  }

  // Coefficients of 1/(1-P(x)), where P lists the individual bead weights.
  static Z[] words(final int n, final int k, final IntUnaryOperator colors) {
    final Z[] counts = new Z[n + 1];
    counts[0] = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      Z sum = Z.ZERO;
      for (int j = 1; j <= Math.min(k, i); ++j) {
        sum = sum.add(counts[i - j].multiply(colors.applyAsInt(j)));
      }
      counts[i] = sum;
    }
    return counts;
  }
}
