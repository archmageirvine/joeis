package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381968 a(a(n)) = A381662(n).
 * @author Gregory Morse
 */
public class A381968 extends LambdaSequence {

  /** Construct the sequence. */
  public A381968() {
    super(1, A381968::term);
  }

  private static Z term(final long n) {
    final long r = Z.valueOf(n).multiply(8).subtract(7).sqrt().add(1).divide(4).longValueExact();
    final long previous = r * (2 * r - 1);
    final long m = 2 * r + 1;
    final long k = n - previous;
    if (k < m && (k & 1) == 1) {
      return Z.valueOf(previous).add(2 * m - k - 1);
    }
    return Z.valueOf(k >= m && (k & 1) == 0 ? n - m : n);
  }
}
