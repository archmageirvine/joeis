package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367434 Number of discrete implications I:L_n^2-&gt; L_n defined on the finite chain L_n={0,1,...n}, which satisfy the ordering principle, i.e., I(x,y)=n if and only if x&lt;=y, with x,y in L_n.
 * @author Gregory Morse
 */
public class A367434 extends LambdaSequence {

  // Number of plane partitions of shape (n, n-1, ..., 1) and height at most h.
  private static Z count(final long n, final long h) {
    Z num = Z.ONE;
    Z den = Z.ONE;
    for (long i = 1; i <= n; ++i) {
      for (long j = i; j <= n; ++j) {
        num = num.multiply(2 * h + i + j);
        den = den.multiply(i + j);
      }
    }
    return num.divide(den);
  }

  protected A367434(final int shift) {
    // Below the diagonal I takes values 0..n-shift, with I(n,0) = 0.
    super(1, n -> count(n, n - shift).subtract(count(n, n - shift - 1)));
  }

  /** Construct the sequence. */
  public A367434() {
    this(1);
  }
}
