package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366446 Number of discrete aggregation functions defined on the finite chain L_n={0,1,...,n-1,n}.
 * @author Gregory Morse
 */
public class A366446 extends LambdaSequence {

  // Boxed plane partitions. For the symmetric case only the upper triangle contributes.
  protected static Z count(final long size, final long height, final boolean symmetric) {
    Z num = Z.ONE;
    Z den = Z.ONE;
    for (long i = 1; i <= size; ++i) {
      for (long j = symmetric ? i : 1; j <= size; ++j) {
        num = num.multiply(i + j - 1 + height);
        den = den.multiply(i + j - 1);
      }
    }
    return num.divide(den);
  }

  protected A366446(final boolean symmetric) {
    super(1, n -> count(n + 1, n, symmetric).subtract(count(n + 1, n - 1, symmetric).multiply2()).add(count(n + 1, n - 2, symmetric)));
  }

  /** Construct the sequence. */
  public A366446() {
    this(false);
  }
}
