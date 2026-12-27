package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A219654 Run lengths in A219652.
 * @author Gregory Morse
 */
public class A219654 extends Sequence0 {

  private Z mStart = Z.ZERO;

  @Override
  public Z next() {
    // Subtracting the factorial digit sum is nondecreasing: a carry
    // can only reduce the digit sum relative to a unit increment.
    final Z start = mStart;
    do {
      mStart = mStart.add(1);
    } while (mStart.subtract(FactorialDigitArithmetic.sum(mStart)).compareTo(start) < 0);
    return mStart.subtract(start);
  }
}
