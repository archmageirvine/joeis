package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.function.IntFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Reversible, necklace and bracelet transforms of indistinct labeled objects.
 * @author Gregory Morse
 */
public class IndistinctLabeledTransform extends CachedSequence {

  /** Type of transform. */
  protected enum Type { BIJ, CIJ, DIJ }

  private final Type mType;
  private final IntFunction<Z> mInput;
  private final int mShift;
  private final ArrayList<Z> mBase = new ArrayList<>();

  /**
   * Transform a given sequence, starting with its first positive index.
   * @param offset first output index
   * @param type type of transform
   * @param input input terms indexed from 1
   */
  protected IndistinctLabeledTransform(final int offset, final Type type, final IntFunction<Z> input) {
    super(offset);
    mType = type;
    mInput = input;
    mShift = 0;
    mBase.add(Z.ZERO);
  }

  /**
   * Construct a sequence shifted left by the indicated transform.
   * @param type type of transform
   * @param shift distance shifted
   * @param initial initial term repeated before the transform
   */
  protected IndistinctLabeledTransform(final Type type, final int shift, final int initial) {
    super(1);
    mType = type;
    mInput = k -> k <= shift ? Z.valueOf(initial) : a(k);
    mShift = shift;
    mBase.add(Z.ZERO);
  }

  @Override
  protected Z compute(final Z index) {
    final int i = index.intValueExact();
    if (i < getOffset()) {
      throw new IllegalArgumentException();
    }
    if (i == 0) {
      return Z.ONE;
    }
    if (i <= mShift) {
      return mInput.apply(i);
    }
    final int n = i - mShift;
    while (mBase.size() < n) {
      a(mBase.size() + mShift);
    }
    // For input F, the base B is F/(1-F) or -log(1-F).
    // Use B = F + F B or B' = F' + F B', respectively.
    final int top = mType == Type.BIJ ? n : n - 1;
    final Z x = mInput.apply(n);
    Z b = x;
    Z square = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final Z y = mInput.apply(k);
      b = b.add(Binomial.binomial(top, k).multiply(y).multiply(mBase.get(n - k)));
      if (mType == Type.DIJ) {
        square = square.add(Binomial.binomial(n, k).multiply(y).multiply(mInput.apply(n - k)));
      }
    }
    mBase.add(b);
    if (mType == Type.BIJ) {
      return b.add(x).divide2();
    }
    if (mType == Type.DIJ) {
      return b.add(x).add(square.divide2()).divide2();
    }
    return b;
  }
}
