package irvine.oeis.a239;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A239660 Triangle read by rows in which row n lists two copies of the n-th row of triangle A237593.
 * @author Gregory Morse
 */
public class A239660 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A239660() {
    super(Mode.DOUBLE_PATH);
  }
}
