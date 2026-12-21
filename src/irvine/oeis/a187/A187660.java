package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A187660 Triangle read by rows: T(n,k) = (-1)^(floor(3*k/2))*binomial(floor((n+k)/2),k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A187660 extends LambdaTable {

  /** Construct the sequence. */
  public A187660() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.NEG_ONE.pow(new Q(Z.THREE.multiply(k), 2).floor())
        .multiply(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k), 2).floor(), Z.valueOf(k))));
  }
}
