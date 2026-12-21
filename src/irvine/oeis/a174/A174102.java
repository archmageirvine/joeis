package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174102 Triangle read by rows: T(n, m) = floor(binomial(n+1, m)* binomial(n+2, m)/(2*m+2)), 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A174102 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174102() {
    super(1, 1, 1, (n, k) ->
      new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(k))), Z.valueOf(k).add(1)
        .multiply(2)).floor());
  }
}
