package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A247908 Least number k such that e - 2*k/u(2*k) &lt; 1/n^n, where u is defined as in Comments.
 * @author Gregory Morse
 */
public class A247908 extends Sequence1 {

  private final int mStep;
  private final int mShift;
  private int mN = 0;
  private int mK = 0;
  private int mIndex = 0;
  private Z mFactorial = Z.ONE;
  private Z mDerangements = Z.ONE;

  protected A247908(final int step, final int shift) {
    mStep = step;
    mShift = shift;
  }

  /** Construct the sequence. */
  public A247908() {
    this(2, 0);
  }

  @Override
  public Z next() {
    final Z scale = Z.valueOf(++mN).pow(mN);
    // u(j) = D(j)/(j-1)! where D(j) counts derangements.
    while (mK == 0 || CR.E.multiply(mDerangements).subtract(mFactorial).abs().multiply(scale).compareTo(CR.valueOf(mDerangements)) >= 0) {
      final int j = mStep * ++mK + mShift;
      while (mIndex < j) {
        mFactorial = mFactorial.multiply(++mIndex);
        mDerangements = mDerangements.multiply(mIndex).add((mIndex & 1) == 0 ? 1 : -1);
      }
    }
    return Z.valueOf(mK);
  }
}
