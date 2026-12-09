package irvine.oeis.a346;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.a000.A000396;

/**
 * A346876 Irregular triangle read by rows in which row n is the "n-th even perfect number" row of A237591, n &gt;= 1.
 * 1.
 * @author Gregory Morse
 */
public class A346876 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A346876() {
    super(Mode.GAP, new A000396());
  }
}
