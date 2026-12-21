package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A189711 Number of non-monotonic functions from [k] to [n-k].
 * @author Gregory Morse
 */
public class A189711 extends LambdaTable {

  /** Construct the sequence. */
  public A189711() {
    super(5, 5, r -> new Integer[] {3, r - 2}, (n, k) ->
      Z.valueOf(n).subtract(k).pow(k).subtract(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1),
        Z.valueOf(k)).multiply(2)).add(Z.valueOf(n).subtract(k)));
  }
}
