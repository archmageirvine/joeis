package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a048.A048673;
import irvine.oeis.a064.A064989;

/**
 * A270430 Numbers n such that A048673(n) and A064216(n) are of the same parity.
 * @author Gregory Morse
 */
public class A270430 extends Sequence1 {

  private final boolean mSame;
  private Sequence mPositions;

  /** Construct the sequence. */
  public A270430() {
    this(true);
  }

  protected A270430(final boolean same) {
    mSame = same;
  }

  @Override
  public Z next() {
    if (mPositions == null) {
      final A064989 inverse = new A064989();
      mPositions = new FilterPositionSequence(1, 1, new A048673(), (k, v) -> (v.isEven() == inverse.a(Z.valueOf(k).multiply2().subtract(1)).isEven()) == mSame);
    }
    return mPositions.next();
  }
}
