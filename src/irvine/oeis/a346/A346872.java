package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000079;

/**
 * A346872 Irregular triangle read by rows in which row n lists the row 2^(n-1) of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346872 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346872() {
    super(Mode.GAP, new A000079());
  }
}
