package irvine.oeis.a173;

import irvine.oeis.triangle.DivisorRows;

/**
 * A173540 Triangle read by rows in which row n lists the proper nondivisors of n, or zero if n &lt;= 2.
 * @author Gregory Morse
 */
public class A173540 extends DivisorRows {

  /** Construct the sequence. */
  public A173540() {
    super(1, 1, DivisorRows::nondivisors);
  }
}
