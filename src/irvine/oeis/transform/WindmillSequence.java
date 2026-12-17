package irvine.oeis.transform;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Fixed points of the cycle or bracelet transform with a shift or with singleton orbits removed.
 * @author Gregory Morse
 */
public class WindmillSequence extends CachedSequence {

  private final int mShift;
  private final Z mLeaves;
  private final boolean mBracelets;
  private final ArrayList<Z> mLog = new ArrayList<>();
  private final ArrayList<Z> mReflections = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param shift shift of transform, or zero to exclude singleton orbits
   * @param leaves number of leaf colors
   * @param bracelets identify mirror images
   */
  protected WindmillSequence(final int shift, final int leaves, final boolean bracelets) {
    super(1);
    mShift = shift;
    mLeaves = Z.valueOf(leaves);
    mBracelets = bracelets;
    mLog.add(Z.ZERO);
    mReflections.add(Z.ZERO);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int k = n - mShift;
    if (k <= 0) {
      return mLeaves;
    }
    while (mLog.size() < k) {
      a(mLog.size() + mShift);
    }
    // Compute x A'/(1-A) and (2A + A^2 + A(x^2))/(1-A(x^2)),
    // initially omitting the singleton contributions involving a(k).
    Z log = Z.ZERO;
    Z ref = Z.ZERO;
    for (int j = 1; j < k; ++j) {
      final Z t = a(j);
      log = log.add(t.multiply(mLog.get(k - j)));
      if (mBracelets) {
        ref = ref.add(t.multiply(a(k - j)));
        if (2 * j <= k) {
          ref = ref.add(t.multiply(2 * j == k ? Z.ONE : mReflections.get(k - 2 * j)));
        }
      }
    }
    Z cycles = log;
    for (int d = 2; d <= k; ++d) {
      if (k % d == 0) {
        cycles = cycles.add(mLog.get(k / d).multiply(Functions.PHI.l(d)));
      }
    }
    final Z c = cycles.divide(k);
    final Z reduced = mBracelets ? c.multiply2().add(ref).divide(4) : c;
    final Z term = n == 1 ? mLeaves : reduced;
    final Z singleton = mShift == 0 ? term : a(k);
    mLog.add(log.add(singleton.multiply(k)));
    if (mBracelets) {
      mReflections.add(ref.add(singleton.multiply2()));
    }
    return mShift == 0 ? term : reduced.add(singleton);
  }
}
