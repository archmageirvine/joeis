package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002145;

/**
 * A402930 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A402930 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Sequence s = new A002145();
    Z prod = Z.ONE;
    while (true) {
      final Z p = s.next();
      if (p.compareTo(mN) > 0) {
        return prod;
      }
      prod = prod.multiply(p.pow(p.multiply(mN).subtract(1).divide(p.square().subtract(1))));
    }
  }
}

