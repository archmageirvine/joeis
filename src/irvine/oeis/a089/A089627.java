package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A089627 T(n,k) = binomial(n,2*k)*binomial(2*k,k) for 0 &lt;= k &lt;= n, triangle read by rows.
 * @author Gregory Morse
 */
public class A089627 extends LambdaTable {

  /** Construct the sequence. */
  public A089627() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO.multiply(k)).multiply(Functions.BINOMIAL.z(Z.TWO
        .multiply(k), Z.valueOf(k))));
  }
}
