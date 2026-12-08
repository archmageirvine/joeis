package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000217;

/**
 * A346873 Triangle read by rows in which row n lists the row A000217(n) of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346873 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346873() {
    super(Mode.GAP, new A000217().skip(1));
  }
}
