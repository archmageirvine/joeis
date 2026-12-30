package irvine.oeis.a274;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A274644 Number of linear extensions of the one-level grid poset G[(1^n), (0^(n-1)), (0^(n-1))].
 * @author Gregory Morse
 */
public class A274644 extends Sequence1 {

  private final int mStep;
  private Z[] mCoeffs;

  /**
   * Construct the sequence for a one-level grid.
   * @param step number of vertices added per block
   */
  protected A274644(final int step) {
    mStep = step;
  }

  /** Construct the sequence. */
  public A274644() {
    this(3);
  }

  @Override
  public Z next() {
    // Wallner's density recurrence in the basis x^i y^(d-i)/(i! (d-i)!).
    if (mCoeffs == null) {
      mCoeffs = new Z[] {Z.ONE, Z.NEG_ONE};
    } else {
      final int d = mCoeffs.length - 1;
      final Z[] next = new Z[d + mStep + 1];
      Arrays.fill(next, Z.ZERO);
      // Integrate in y from x to y, then in x once or twice.
      for (int i = 0; i <= d; ++i) {
        next[i + mStep - 2] = mCoeffs[i];
        next[d + mStep - 1] = next[d + mStep - 1].subtract(mCoeffs[i].multiply(Binomial.binomial(d + 1, i)));
      }
      // Multiply by y - x.
      for (int i = next.length - 1; i > 0; --i) {
        next[i] = next[i].multiply(next.length - 1 - i).subtract(next[i - 1].multiply(i));
      }
      mCoeffs = next;
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < mCoeffs.length; ++i) {
      sum = sum.add(mCoeffs[i].multiply(Binomial.binomial(mCoeffs.length, i + 1)));
    }
    return sum;
  }
}
