package irvine.oeis.a339;

import irvine.oeis.a000.A000041;
import irvine.oeis.a000.A000203;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A339278 Irregular triangle read by rows T(n,k), (n &gt;= 1, k &gt;= 1), in which the partition number A000041(n-1) is the length of row n and every column k is A000203, the sum of divisors function.
 * @author Gregory Morse
 */
public class A339278 extends RepeatedColumns {

  /** Construct the sequence. */
  public A339278() {
    super(1, new A000041(), new A000203());
  }
}
