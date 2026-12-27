package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A370254 a(0) = 1, a(n) = result of eliminating the digit 7 from the sum of all previous terms for n&gt;=1.
 * @author Gregory Morse
 */
public class A370254 extends Sequence0 {

  private Z mSum = Z.ZERO;
  private boolean mFirst = true;

  @Override
  public Z next() {
    final Z term;
    if (mFirst) {
      mFirst = false;
      term = Z.ONE;
    } else {
      final String digits = mSum.toString().replace("7", "");
      term = digits.isEmpty() ? Z.ZERO : new Z(digits);
    }
    mSum = mSum.add(term);
    return term;
  }
}
