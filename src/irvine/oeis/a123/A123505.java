package irvine.oeis.a123;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A123505 Lengths of bit runs in A123504.
 * @author Gregory Morse
 */
public class A123505 extends AbstractSequence {

  private final CR mStep;
  private long mK = 0;
  private Z mLast = Z.ONE;
  private Z mLength = Z.ZERO;
  private boolean mOdd;

  protected A123505(final int index) {
    super(2);
    mStep = CR.PI.divide(new ZetaZero(index));
  }

  /** Construct the sequence. */
  public A123505() {
    this(1);
  }

  @Override
  public Z next() {
    // Consecutive nonempty intervals can have the same sign if an interval is skipped.
    while (true) {
      final Z end = mStep.multiply(++mK).exp().floor();
      if (end.compareTo(mLast) > 0) {
        final Z length = end.subtract(mLast);
        mLast = end;
        final boolean odd = (mK & 1) != 0;
        if (mLength.isZero() || odd == mOdd) {
          mOdd = odd;
          mLength = mLength.add(length);
        } else {
          mOdd = odd;
          final Z res = mLength;
          mLength = length;
          return res;
        }
      }
    }
  }
}
