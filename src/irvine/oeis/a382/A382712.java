package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a381.A381019;

/**
 * A382712 Regarding A381019 as a permutation of the natural numbers, this is the cycle with smallest term 8, read in the reverse direction.
 * in the reverse direction.
 * @author Gregory Morse
 */
public class A382712 extends AbstractSequence {

  /** Construct the sequence. */
  public A382712() {
    super(1);
  }

  private final A381019.Inverse mA = new A381019.Inverse();
  private Z mK;
  @Override
  public Z next() {
    mK = mK == null ? Z.EIGHT : mA.a(mK);
    return mK;
  }
}
