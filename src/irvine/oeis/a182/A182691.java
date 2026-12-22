package irvine.oeis.a182;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * A182691 Composite Beatty sequence of sqrt(2).
 * @author Gregory Morse
 */
public class A182691 extends Sequence1 {

  private final IrrationalBeattySequence mLower = new IrrationalBeattySequence(1, CR.SQRT2);
  private final IrrationalBeattySequence mUpper = new IrrationalBeattySequence(1, CR.TWO.add(CR.SQRT2));
  private Z mA = Z.ONE;
  private boolean mLowerNext = false;

  @Override
  public Z next() {
    mA = (mLowerNext ? mLower : mUpper).a(mA);
    mLowerNext = !mLowerNext;
    return mA;
  }

  /** Construct the sequence. */
  public A182691() {
    super();
  }
}
