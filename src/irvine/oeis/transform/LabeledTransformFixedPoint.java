package irvine.oeis.transform;

import java.util.AbstractList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Sequences shifted or doubled by the labeled BHJ and CHJ transforms.
 * @author Gregory Morse
 */
public class LabeledTransformFixedPoint extends CachedSequence {

  private final int mShift;
  private final Z mInitial;
  private final boolean mReversible;

  /**
   * Construct the sequence.
   * @param shift distance shifted, or zero for doubling
   * @param initial initial term
   * @param reversible use BHJ instead of CHJ
   */
  protected LabeledTransformFixedPoint(final int shift, final int initial, final boolean reversible) {
    super(1);
    mShift = shift;
    mInitial = Z.valueOf(initial);
    mReversible = reversible;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= Math.max(2, mShift + 1)) {
      return mInitial;
    }
    final int k = n - mShift;
    // In the doubling case the singleton contributes a(n) on both sides.
    final List<Z> terms = new AbstractList<>() {
      @Override
      public Z get(final int i) {
        return i + 1 == n ? Z.ZERO : a(i + 1);
      }

      @Override
      public int size() {
        return k;
      }
    };
    return mReversible ? BhjTransformSequence.t(terms, k) : ChjTransformSequence.t(terms, k);
  }
}
