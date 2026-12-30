package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.FactorialBaseDigits;

/**
 * A265905 a(1) = 1; for n &gt; 1, a(n) = a(n-1) + A153880(a(n-1)).
 * @author Gregory Morse
 */
public class A265905 extends Sequence1 {

  private Z mA = Z.ONE;

  protected Z shift(final Z n) {
    return FactorialBaseDigits.shiftLeft(n);
  }

  @Override
  public Z next() {
    final Z res = mA;
    mA = mA.add(shift(mA));
    return res;
  }
}
