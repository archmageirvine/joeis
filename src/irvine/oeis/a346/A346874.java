package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000225;

/**
 * A346874 Irregular triangle read by rows in which row n lists the row 2^n - 1 of A237591, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346874 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346874() {
    super(Mode.GAP, new A000225().skip(1));
  }
}
