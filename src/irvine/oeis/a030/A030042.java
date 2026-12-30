package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A030042 Unreduced numerator of volume of best symplectic packing of n balls in 4-dimensional ball.
 * @author Gregory Morse
 */
public class A030042 extends Sequence1 {

  private final boolean mNumerator;
  private int mN = 0;

  protected A030042(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A030042() {
    this(true);
  }

  @Override
  public Z next() {
    if (mN >= 8) {
      return Z.ONE; // Full packing from nine balls onwards.
    }
    ++mN;
    // Exceptional classes have sum m_i = 3d - 1 and sum m_i^2 = d^2 + 1.
    // Cauchy bounds d. For at most eight balls the maximal feasible d
    // is attained by balanced multiplicities, and d/(3d - 1) decreases.
    int num = 1;
    int den = 1;
    for (int d = 1; (3 * d - 1) * (3 * d - 1) <= mN * (d * d + 1); ++d) {
      final int s = 3 * d - 1;
      final int q = s / mN;
      final int r = s % mN;
      if (mN * q * q + r * (2 * q + 1) == d * d + 1 && mN * d * d < s * s) {
        num = mN * d * d;
        den = s * s;
      }
    }
    // The table writes the two-ball case in lowest terms, but retains
    // the square denominator for five balls.
    return Z.valueOf((mNumerator ? num : den) / (mN == 2 ? 2 : 1));
  }
}
