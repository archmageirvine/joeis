package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000040;

/**
 * A346871 Irregular triangle read by rows in which row n lists the row A000040(n) of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346871 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346871() {
    super(Mode.GAP, new A000040());
  }
}
