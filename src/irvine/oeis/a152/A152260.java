package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A152260 Triangle T(n, k) = [x^k] p(n, x), where p(n, x) = (1/n)*(1-x)^(2*n) * Sum_{j &gt;= 0} binomial(n+j-1, j) * j^n * x^(j-1).
 * @author Gregory Morse
 */
public class A152260 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A152260() {
    super(1, 1, 1, (n, k) -> new Q(1, n).multiply(Integers.SINGLETON.sum(1, k, j -> Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k).subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(j).subtract(1), Z.valueOf(j))).multiply(Z.NEG_ONE.pow(Z.valueOf(k).add(j))).multiply(Z.valueOf(j).pow(n)))).toZ());
  }
}
