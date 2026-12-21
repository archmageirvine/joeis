package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A326425 E.g.f.: 2*cos(1) - Sum_{n&gt;=0} (x^n + i)^n * exp(-i*x^n) / n!, where i^2 = -1.
 * @author Gregory Morse
 */
public class A326425 extends AbstractSequence {

  private int mN;

  /**
   * Construct the series.
   * @param offset first index
   */
  protected A326425(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A326425() {
    this(0);
  }

  protected int degree(final int n) {
    return n;
  }

  // Negative real part of i^u (-i)^v.
  protected int sign(final int u, final int v) {
    return ((u - v) & 1) != 0 ? 0 : ((u - v) & 2) == 0 ? -1 : 1;
  }

  @Override
  public Z next() {
    final int n = degree(++mN);
    if (n == 0) {
      return Z.ONE;
    }
    final Z f = Functions.FACTORIAL.z(n);
    Z sum = Z.ZERO;
    for (int r = 1; r <= n; ++r) {
      if (n % r == 0) {
        final int s = n / r;
        // Choose j powers of x^r from the binomial and s-j from the exponential.
        for (int j = 0; j <= Math.min(r, s); ++j) {
          final int sign = sign(r - j, s - j);
          if (sign != 0) {
            final Z den = Functions.FACTORIAL.z(j).multiply(Functions.FACTORIAL.z(r - j)).multiply(Functions.FACTORIAL.z(s - j));
            sum = sum.add(f.divide(den).multiply(sign));
          }
        }
      }
    }
    return sum;
  }
}
