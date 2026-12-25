package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A163937 Triangle related to the o.g.f.s. of the right-hand columns of A028421 (E(x,m=2,n)).
 * @author Gregory Morse
 */
public class A163937 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A163937() {
    super(1, 1, 1, (n, m) -> Rationals.SINGLETON.sum(0, Z.valueOf(m).subtract(1).longValueExact(), k -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).add(k).add(1))).multiply(new Q(Z.valueOf(m).subtract(k), Functions.FACTORIAL.z(1))).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k))).multiply(Functions.STIRLING1.z(Z.valueOf(m).add(n).subtract(k).subtract(1), Z.valueOf(m).subtract(k)))).toZ());
  }
}
