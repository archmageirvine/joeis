package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A391488 Triangle read by rows: T(n,k) is the number of endofunctions on [n] where the difference between the smallest and largest values in the image of the function is k, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A391488 extends LambdaTable {

  /** Construct the sequence. */
  public A391488() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) ->
      Z.valueOf(k).equals(Z.ZERO) ? Z.valueOf(n) : Z.valueOf(n).subtract(k).multiply(Z.valueOf(k).add(1)
        .pow(n).subtract(Z.valueOf(k).pow(n).multiply(2)).add(Z.valueOf(k).subtract(1).pow(n))));
  }
}
