package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007305;
import irvine.oeis.a007.A007306;
import irvine.oeis.triangle.Triangle;

/**
 * A348051 Triangle T(j,k) of numerators of relativistically added fractional velocities w(u,v)=(u+v)/(u*v+1), with velocities enumerated by the Farey series, i.e., u(m) = v(m) = A007305(m)/A007306(m), m&gt;=2.
 * @author Gregory Morse
 */
public class A348051 extends Triangle {

  private final DirectSequence mNum = DirectSequence.create(new A007305());
  private final DirectSequence mDen = DirectSequence.create(new A007306());

  /** Construct the sequence. */
  public A348051() {
    super(2);
  }

  protected Z select(final Q q) {
    return q.num();
  }

  private Q velocity(final int n) {
    return new Q(mNum.a(n + 2), mDen.a(n + 2));
  }

  @Override
  protected Z compute(final int n, final int k) {
    final Q u = velocity(n);
    final Q v = velocity(k);
    return select(u.add(v).divide(Q.ONE.add(u.multiply(v))));
  }
}
