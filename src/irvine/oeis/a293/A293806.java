package irvine.oeis.a293;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A293806 a(0) = a(1) = 1; a(n) = [x^n] Product_{k=1..n-1} 1/(1 - x^a(k)).
 * @author Gregory Morse
 */
public class A293806 extends Sequence0 {

  private final boolean mColored;
  private final List<Z> mParts = new ArrayList<>();
  private Z[] mCoeffs = {};
  private int mN = -1;

  protected A293806(final boolean colored) {
    mColored = colored;
  }

  /** Construct the sequence. */
  public A293806() {
    this(false);
  }

  private void include(final Z part) {
    if (part.compareTo(Z.valueOf(mCoeffs.length)) < 0) {
      final int k = part.intValue();
      // For large parts use the short binomial expansion of (1-x^k)^(-k).
      if (mColored && k > mCoeffs.length / k) {
        final Z[] weights = new Z[(mCoeffs.length - 1) / k + 1];
        weights[0] = Z.ONE;
        for (int j = 1; j < weights.length; ++j) {
          weights[j] = weights[j - 1].multiply(k + j - 1).divide(j);
        }
        for (int i = mCoeffs.length - 1; i >= k; --i) {
          for (int j = 1; j <= i / k; ++j) {
            mCoeffs[i] = mCoeffs[i].add(mCoeffs[i - j * k].multiply(weights[j]));
          }
        }
        return;
      }
      for (int c = 0; c < (mColored ? k : 1); ++c) {
        for (int j = k; j < mCoeffs.length; ++j) {
          mCoeffs[j] = mCoeffs[j].add(mCoeffs[j - k]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      if (mN == 1) {
        mParts.add(Z.ONE);
      }
      return Z.ONE;
    }
    if (mN >= mCoeffs.length) {
      mCoeffs = new Z[2 * mN];
      Arrays.fill(mCoeffs, Z.ZERO);
      mCoeffs[0] = Z.ONE;
      for (final Z part : mParts) {
        include(part);
      }
    }
    final Z res = mCoeffs[mN];
    mParts.add(res);
    include(res);
    return res;
  }
}
