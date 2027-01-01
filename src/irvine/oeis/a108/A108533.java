package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A108533 Strong digits in the decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A108533 extends Sequence1 {

  private final A000796 mPi = new A000796();
  private final int mSign;
  private long mLeft = mPi.next().longValue();
  private long mMiddle = mPi.next().longValue();
  private long mPosition = 1;

  /**
   * Construct a digit filter.
   * @param sign sign of the central digit minus the mean of its neighbors, or zero for balanced positions
   */
  protected A108533(final int sign) {
    mSign = sign;
  }

  /** Construct the sequence. */
  public A108533() {
    this(1);
  }

  @Override
  public Z next() {
    while (true) {
      final long right = mPi.next().longValue();
      final long digit = mMiddle;
      final int sign = Long.compare(2 * digit, mLeft + right);
      mLeft = digit;
      mMiddle = right;
      ++mPosition;
      if (sign == mSign) {
        return Z.valueOf(sign == 0 ? mPosition : digit);
      }
    }
  }
}
