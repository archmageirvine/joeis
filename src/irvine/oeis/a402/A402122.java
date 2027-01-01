package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A402122 Smallest x &gt;= 1 such that x &lt; li(prime(n+x))-li(prime(n)).
 * @author Sean A. Irvine
 */
public class A402122 extends A000040 {

  @Override
  public Z next() {
    final Z p = super.next();
    final CR lip = CrFunctions.LI.cr(p);
    long x = 0;
    Z q = p;
    while (true) {
      q = mPrime.nextPrime(q);
      ++x;
      if (CrFunctions.LI.cr(q).compareTo(lip.add(x)) > 0) {
        return Z.valueOf(x);
      }
    }
  }
}
