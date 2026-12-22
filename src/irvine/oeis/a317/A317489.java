package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A317489 Irregular triangle read by rows. For n &gt;= 3 and 1 &lt;= k &lt;= floor(n/3), T(n,k) is the number of palindromic compositions of n into k parts of size at least 3.
 * @author Gregory Morse
 */
public class A317489 extends LambdaTable {

  /** Construct the sequence. */
  public A317489() {
    super(3, 3, r -> new Integer[] {1, Math.floorDiv(r, 3)}, (n, k) ->
      (Z.valueOf(n).mod(Z.TWO).equals(Z.ONE) && Z.valueOf(k)
        .mod(Z.TWO).equals(Z.ZERO)) ? Z.ZERO : Functions.BINOMIAL.z(new Q(Z.valueOf(n).subtract(1),
        2).floor().subtract(k), new Q(Z.valueOf(k).subtract(1), 2).floor()));
  }
}
