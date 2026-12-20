package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.a082.A082912;

/**
 * A096618 Least k such that H(k) &gt;= 10^n, where H(k) is the harmonic number Sum_{i=1..k} 1/i.
 * @author Georg Fischer
 */
public class A096618 extends A082912 {

  private boolean mFirst = true;

  @Override
  public Z next() {
    final Z k = super.next();
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    // H(k) is never integral for k > 1.
    return k;
  }
}
