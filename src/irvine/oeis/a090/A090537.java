package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090537 Least n-digit prime using digit 3 once and rest all 1, or 0 if no such prime exists.
 * @author Gregory Morse
 */
public class A090537 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z ones = Z.TEN.pow(++mN).divide(9);
    for (Z d = Z.TWO; d.compareTo(ones.multiply(9)) <= 0; d = d.multiply(10)) {
      final Z p = ones.add(d);
      if (p.isProbablePrime()) {
        return p;
      }
    }
    return Z.ZERO;
  }
}
