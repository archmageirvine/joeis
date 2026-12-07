package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a354.A354169;

/**
 * A355889 Concatenate the exponents of the powers of 2 in A354169(k) in increasing order, for k = 1, 2, 3, ...
 * @author Gregory Morse
 */
public class A355889 extends AbstractSequence {

  /** Construct the sequence. */
  public A355889() {
    super(1);
  }

  private final A354169 mA = new A354169();
  private int mPending = -1;
  @Override
  public Z next() {
    if (mPending >= 0) {
      final int high = mPending;
      mPending = -1;
      return Z.valueOf(high);
    }
    do {
      mA.advance();
    } while (mA.lowBit() < 0);
    if (mA.lowBit() != mA.highBit()) {
      mPending = mA.highBit();
    }
    return Z.valueOf(mA.lowBit());
  }
}
