package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A337977 Triangle T(n,m) = C(n-1,n-m)*Sum_{k=1..n} C(2*k-2,k-1)*C(n-m,m-k)/m, m&gt;0, n&gt;0, n&gt;=m.
 * @author Gregory Morse
 */
public class A337977 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A337977() {
    super(1, 1, 1, (n, m) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(n).subtract(m))).multiply(Rationals.SINGLETON.sum(1, n, k -> new Q(Functions.BINOMIAL.z(Z.TWO.multiply(k).subtract(2), Z.valueOf(k).subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(m), Z.valueOf(m).subtract(k))), m))).toZ());
  }
}
