package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A294508 Regular triangular array read by rows: T(n,m) = pi(n*m) - pi(n)*pi(m) for n &gt; 0 and 0 &lt; m &lt;= n.
 * @author Gregory Morse
 */
public class A294508 extends LambdaTable {

  /** Construct the sequence. */
  public A294508() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.PRIME_PI.z(Z.valueOf(n).multiply(k)).subtract(Functions.PRIME_PI.z(n)
        .multiply(Functions.PRIME_PI.z(k))));
  }
}
