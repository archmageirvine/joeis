package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A304236 Triangle T(n,k) = T(n-1,k) + 3*T(n-2,k-1) for k = 0..floor(n/2), with T(0,0) = 1, T(n,k) = 0 for n or k &lt; 0, read by rows.
 * @author Gregory Morse
 */
public class A304236 extends LambdaTable {

  /** Construct the sequence. */
  public A304236() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      Z.THREE.pow(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(k))));
  }
}
