package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.a403.A403854;

/**
 * A398809 Number of integer quadruples (w,x,y,z), all &gt; 0, such that w &lt;= s, x &lt;= t, y &lt;= u, z &lt;= v for some factorization n = s*t*u*v.
 * @author Sean A. Irvine
 */
public class A398809 extends A403854 {

  protected int mN = 0;

  @Override
  public Z next() {
    return t(++mN, 4);
  }
}
