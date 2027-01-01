package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180083 Smallest k such that digit sum of k &gt; previous term.
 * @author Gregory Morse
 */
public class A180083 extends Sequence1 {

  private Z mA = Z.NEG_ONE;

  @Override
  public Z next() {
    final Z[] qr = mA.add(1).divideAndRemainder(Z.valueOf(9));
    mA = Z.TEN.pow(qr[0].intValueExact()).multiply(qr[1].add(1)).subtract(1);
    return mA;
  }
}
