package irvine.oeis.a156;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a157.A157019;

/**
 * A156838 Row sums of triangle A156837.
 * @author Gregory Morse
 */
public class A156838 extends Sequence1 {

  private final A157019 mA = new A157019();
  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sumdiv(++mN, mA::a);
  }
}
