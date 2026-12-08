package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a014.A014105;

/**
 * A346864 Irregular triangle read by rows in which row n lists the row A014105(n) of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346864 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346864() {
    super(Mode.GAP, new A014105().skip(1));
  }
}
