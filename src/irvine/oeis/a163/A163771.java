package irvine.oeis.a163;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a056.A056040;
import irvine.oeis.triangle.Triangle;

/**
 * A163771 Triangle interpolating the swinging factorial (A056040) restricted to even indices with its binomial inverse. Same as interpolating the central trinomial coefficients (A002426) with the central binomial coefficients (A000984).
 * @author Gregory Morse
 */
public class A163771 extends Triangle {

  private final A056040 mSwing = new A056040();
  private Z[] mValues = {};
  private final int mParity;
  private final boolean mPositive;

  protected A163771(final int parity, final boolean positive) {
    mParity = parity;
    mPositive = positive;
  }

  /** Construct the sequence. */
  public A163771() {
    this(0, false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n >= mValues.length) {
      // The right edge is the swinging factorial; take successive sums or differences.
      mValues = Arrays.copyOf(mValues, n + 1);
      mValues[n] = mSwing.a(2L * n + mParity);
      for (int j = n - 1; j >= 0; --j) {
        mValues[j] = mValues[j + 1].signedAdd(mPositive, mValues[j]);
      }
    }
    return mValues[k];
  }
}
