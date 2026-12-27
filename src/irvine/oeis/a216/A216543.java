package irvine.oeis.a216;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A216543 Decimal expansion of 4*Sum_{k=1..50000} (-1)^(k-1)/(2k-1).
 * @author Gregory Morse
 */
public class A216543 extends DecimalExpansionSequence {

  private static CR remainder(final int n) {
    // For even n the remainder is the integral of x^(2n)/(1+x^2)
    // from 0 to 1. Expand in powers of (1-x^2)/2 and integrate
    // by parts: successive terms have ratio k/(2n+2k+1) < 1/2.
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int guard = Integer.SIZE + 2;
        Z t = Z.ONE.shiftLeft(guard - precision).divide(4L * n + 2);
        Z sum = Z.ZERO;
        for (long k = 1; !t.isZero(); ++k) {
          sum = sum.add(t);
          t = t.multiply(k).divide(2L * n + 2 * k + 1);
        }
        return scale(sum, -guard);
      }
    };
  }

  /**
   * Construct the sequence.
   * @param offset decimal offset
   * @param n even number of terms
   * @param multiplier scale factor
   */
  protected A216543(final int offset, final int n, final int multiplier) {
    super(offset, CR.PI.shiftRight(2).subtract(remainder(n)).multiply(multiplier));
  }

  /** Construct the sequence. */
  public A216543() {
    this(1, 50000, 4);
  }
}
