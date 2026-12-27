package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A214398 Triangle where the g.f. of column k is 1/(1-x)^(k^2) for k&gt;=1, as read by rows n&gt;=1.
 * @author Gregory Morse
 */
public class A214398 extends LambdaTable {

  /** Construct the sequence. */
  public A214398() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(k).square().add(n).subtract(k).subtract(1), Z.valueOf(n).subtract(k)));
  }
}
