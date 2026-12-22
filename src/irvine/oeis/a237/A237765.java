package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A237765 Triangular array read by rows: T(n,k) = binomial(n,2)*binomial(n,k), n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A237765 extends LambdaTable {

  /** Construct the sequence. */
  public A237765() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k))));
  }
}
