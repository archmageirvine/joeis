package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A127625 Triangle T(n,k) = binomial(n-1,k-1)*A001511(k), 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A127625 extends LambdaTable {

  /** Construct the sequence. */
  public A127625() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .multiply(Functions.VALUATION.z(Z.TWO.multiply(k), Z.TWO)));
  }
}
