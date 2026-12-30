package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a033.A033307;

/**
 * A361973 Decimal expansion of twice the Champernowne constant.
 * @author Gregory Morse
 */
public class A361973 extends Sequence0 {

  private final A033307 mDigits = new A033307();
  private long mDigit = -1;

  @Override
  public Z next() {
    if (mDigit < 0) {
      mDigit = mDigits.next().longValue();
    }
    final long t = mDigit * 2;
    mDigit = mDigits.next().longValue();
    return Z.valueOf((t + mDigit / 5) % 10);
  }
}
