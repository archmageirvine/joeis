package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A373079 Decimal digits of Pi selected by stepping forward d places at digit d or 10 places if d=0.
 * @author Gregory Morse
 */
public class A373079 extends Sequence1 {

  private final A000796 mPi = new A000796();

  @Override
  public Z next() {
    final Z d = mPi.next();
    mPi.skip(d.isZero() ? 9 : d.longValue() - 1);
    return d;
  }
}
