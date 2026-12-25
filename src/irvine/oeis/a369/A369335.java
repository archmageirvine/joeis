package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369335 a(n) is the sum of the numbers inside a square of side length 2n+1 located in Pascal's triangle at and below row n.
 * @author Gregory Morse
 */
public class A369335 extends LambdaSequence {

  private static Z sum(final long n) {
    // Sum the omitted lower tails by columns, using the hockey-stick identity.
    final long top = Math.multiplyExact(3, n);
    Z a = Z.valueOf(top + 1);
    Z b = Z.valueOf(n + 1);
    Z tails = Z.ZERO;
    for (long j = 0; j < n; ++j) {
      tails = tails.add(a.subtract(b));
      a = a.multiply(top - j).divide(j + 2);
      final long r = n + 2 * j + 1;
      b = b.multiply(r + 2).multiply(r + 1).divide(j + 2).divide(r - j);
    }
    return Z.ONE.shiftLeft(top + 1).subtract(Z.ONE.shiftLeft(n)).subtract(tails.multiply2());
  }

  /** Construct the sequence. */
  public A369335() {
    super(0, A369335::sum);
  }
}
