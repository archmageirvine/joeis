package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.Sequence;

/**
 * Invert the palette-count binomial transform with explicit finite support.
 * @author Gregory Morse
 */
public class ExactPaletteColorings extends AbstractSequence {
  private final Sequence mExact;
  private final int mLast;
  private final boolean mFinite;
  private long mN;

  /**
   * Derive exact-color counts from the counts for a palette of each size.
   * @param offset first number of colors to report
   * @param palette palette-count sequence with earlier counts zero
   * @param last largest possible number of colors
   * @param finite whether to end the finite list rather than extend it by zeros
   */
  protected ExactPaletteColorings(final int offset, final Sequence palette, final int last, final boolean finite) {
    super(offset);
    mExact = new InverseBinomialTransformSequence(0, new PrependSequence(0, palette, new long[palette.getOffset()]), 0).skip(offset);
    mLast = last;
    mFinite = finite;
    mN = offset - 1L;
  }

  @Override
  public Z next() {
    return ++mN <= mLast ? mExact.next() : mFinite ? null : Z.ZERO;
  }
}
