package irvine.oeis.a289;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289473 Number of Dyck paths of semilength 3*n and height n.
 * @author Gregory Morse
 */
public class A289473 extends LambdaSequence {

  protected A289473(final int factor) {
    super(0, n -> dyck(factor * n, Math.toIntExact(n)));
  }

  /** Construct the sequence. */
  public A289473() {
    this(3);
  }

  static Z dyck(final long semilength, final int height) {
    if (height == 0) {
      return semilength == 0 ? Z.ONE : Z.ZERO;
    }
    if (height > semilength) {
      return Z.ZERO;
    }
    return bounded(semilength, height).subtract(bounded(semilength, height - 1));
  }

  private static Z bounded(final long semilength, final int height) {
    final long period = height + 2L;
    final long steps = 2 * semilength;
    Z sum = Z.ZERO;
    // Reflection at the two forbidden levels -1 and height + 1.
    for (long k = semilength - ((semilength + 1) / period) * period; k <= steps; k += period) {
      sum = sum.add(Binomial.binomial(steps, k)).subtract(Binomial.binomial(steps, k + 1));
    }
    return sum;
  }
}
