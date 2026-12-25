package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A343960 Triangle read by rows: T(n,m) = Sum_{k=1..m} (k/n)*binomial(n,m-k)*binomial(n,m), n &gt;= m &gt;= 1.
 * @author Gregory Morse
 */
public class A343960 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A343960() {
    super(1, 1, 1, (n, m) -> Rationals.SINGLETON.sum(1, n, k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(m).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(m))).multiply(k), n)).toZ());
  }
}
