package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.a057.A057162;
import irvine.oeis.a057.A057164;

/**
 * A080973 A014486-encoding of the "Moose trees".
 * @author Gregory Morse
 */
public class A080973 extends A080293 {

  private final A080292 mPeriod = new A080292();

  @Override
  public Z next() {
    Z t = super.next();
    for (long k = mPeriod.next().longValueExact() / 2; k > 0; --k) {
      t = A057162.reflectBinTree(A057164.bcr(t));
    }
    return t;
  }
}
