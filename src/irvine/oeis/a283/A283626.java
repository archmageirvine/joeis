package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.a403.A403854;

/**
 * A283626 Number of integer triples (x,y,z), x &gt; 0, y &gt; 0, z &gt; 0, such that x &lt;= p, y &lt;= q, z &lt;= r for any factorization n = p*q*r.
 * @author Sean A. Irvine
 */
public class A283626 extends A403854 {

  private int mN = 0;

  @Override
  public Z next() {
    return t(++mN, 3);
  }
}
