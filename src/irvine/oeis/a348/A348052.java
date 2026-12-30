package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A348052 Triangle T(j,k) of denominators of relativistically added fractional velocities w(u,v)=(u+v)/(u*v+1), with velocities enumerated by the Farey series, i.e., u(m) = v(m) = A007305(m)/A007306(m), m&gt;=2.
 * @author Gregory Morse
 */
public class A348052 extends A348051 {

  @Override
  protected Z select(final Q q) {
    return q.den();
  }
}
