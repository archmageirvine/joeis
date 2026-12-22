package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A339236 Irregular triangle of incomplete Leonardo numbers read by rows. T(n, k) = 2*(Sum_{j=0..k} binomial(n-j, j)) - 1, for n&gt;=0 and 0&lt;=k&lt;=floor(n/2).
 * @author Gregory Morse
 */
public class A339236 extends LambdaTable {

  /** Construct the sequence. */
  public A339236() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(j), Z.valueOf(j)))
        .multiply(2).subtract(1));
  }
}
