package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331772 a(n) = Sum_{-n&lt;i&lt;n, -n&lt;j&lt;n, gcd{i,j}=2} (n-|i|)*(n-|j|).
 * @author Gregory Morse
 */
public class A331772 extends LambdaSequence {

  protected A331772(final int gcd, final int divisor) {
    super(1, n -> {
      final int m = Math.toIntExact(n) - 1;
      final Z positive = A331762.weighted(m, m, gcd);
      return positive.add(Z.valueOf(n).multiply(Math.max(0, n - gcd))).multiply(4).divide(divisor);
    });
  }

  /** Construct the sequence. */
  public A331772() {
    this(2, 1);
  }
}
