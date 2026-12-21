package irvine.oeis.a339;

import irvine.oeis.a000.A000005;
import irvine.oeis.a000.A000070;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A339258 Triangle read by rows T(n,k), (n &gt;= 1, k &gt; = 1), in which row n has length A000070(n-1) and every column gives A000005, the number of divisors function.
 * @author Gregory Morse
 */
public class A339258 extends RepeatedColumns {

  /** Construct the sequence. */
  public A339258() {
    super(1, new A000070(), new A000005());
  }
}
