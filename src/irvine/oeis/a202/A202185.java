package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A202185 Triangle T(n,m) = coefficient of x^n in expansion of x^m*(x+1)^(log(1+x)*m) = sum(n&gt;=m, T(n,m) x^n*m!/n!).
 * @author Gregory Morse
 */
public class A202185 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A202185() {
    super(1, 1, 1, (n, m) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(m))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(m).longValueExact(), k -> new Q(Functions.FACTORIAL.z(Z.TWO.multiply(k)).multiply(Z.valueOf(m).pow(k)).multiply(Functions.STIRLING1.z(Z.valueOf(n).subtract(m), Z.TWO.multiply(k))), Functions.FACTORIAL.z(k)))).toZ());
  }
}
