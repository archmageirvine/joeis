package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.a010.A010815;

/**
 * A007706 a(n) = 1 + coefficient of x^n in Product_{k&gt;=1} (1-x^k) (essentially the expansion of the Dedekind function eta(x)).
 * @author Sean A. Irvine
 */
public class A007706 extends A010815 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
