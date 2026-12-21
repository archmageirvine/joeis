package irvine.oeis.a337;

import irvine.oeis.a000.A000070;
import irvine.oeis.a000.A000203;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A337209 Triangle read by rows T(n,k), (n &gt;= 1, k &gt; = 1), in which row n has length A000070(n-1) and every column gives A000203, the sum of divisors function.
 * @author Gregory Morse
 */
public class A337209 extends RepeatedColumns {

  /** Construct the sequence. */
  public A337209() {
    super(1, new A000070(), new A000203());
  }
}
