package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a181.A181391;

/**
 * A171889 a(n) = number immediately following n-th 0 in A181391.
 * @author Gregory Morse
 */
public class A171889 extends AbstractSequence {

  /** Construct the sequence. */
  public A171889() {
    super(1);
  }

  private final Sequence mA = new A181391();
  private Z mLast = Z.ONE;
  @Override
  public Z next() {
    while (!mLast.isZero()) {
      mLast = mA.next();
    }
    mLast = mA.next();
    return mLast;
  }
}
