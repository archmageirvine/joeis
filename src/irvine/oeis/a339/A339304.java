package irvine.oeis.a339;

import irvine.oeis.a000.A000005;
import irvine.oeis.a000.A000041;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A339304 Irregular triangle read by rows T(n,k) in which row n has length the partition number A000041(n-1) and columns k give the number of divisors function A000005, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A339304 extends RepeatedColumns {

  /** Construct the sequence. */
  public A339304() {
    super(1, new A000041(), new A000005());
  }
}
