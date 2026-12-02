package irvine.oeis;

import irvine.math.z.Z;

/**
 * Digit complement followed by reversal in the specified base.
 * @author Gregory Morse
 */
public class ComplementReverseSequence extends Sequence0 {
  private final int mBase;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param base the digit base
   */
  protected ComplementReverseSequence(final int base) {
    mBase = base;
  }

  @Override
  public Z next() {
    long m = ++mN;
    Z r = Z.ZERO;
    do {
      r = r.multiply(mBase).add(mBase - 1 - m % mBase);
      m /= mBase;
    } while (m != 0);
    return r;
  }
}
