package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A347823 Triangle read by rows: T(n,k) = (n+k+1)*binomial(n,k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A347823 extends LambdaTable {

  /** Construct the sequence. */
  public A347823() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.valueOf(n).add(k).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
