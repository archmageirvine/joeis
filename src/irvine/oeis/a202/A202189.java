package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A202189 Triangle read by rows: T(n,k) = (n!/k!) * [x^n] x^k*(1+x+x^2)^(k*x).
 * @author Gregory Morse
 */
public class A202189 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A202189() {
    super(1, 1, 1, (n, m) -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(m)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(m).longValueExact(), k -> Rationals.SINGLETON.sum(k, Z.valueOf(n).subtract(m).subtract(k).longValueExact(), i -> new Q(Functions.STIRLING1.z(Z.valueOf(i), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(n).subtract(m).subtract(k).subtract(i))), Functions.FACTORIAL.z(i))).multiply(Z.valueOf(m).pow(k)))).toZ());
  }
}
