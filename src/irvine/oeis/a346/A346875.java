package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000384;

/**
 * A346875 Irregular triangle read by rows in which row n lists the row A000384(n) of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346875 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346875() {
    super(Mode.GAP, new A000384().skip(1));
  }
}
