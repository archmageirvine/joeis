package irvine.oeis.a237;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A237593 Triangle read by rows in which row n lists the elements of the n-th row of A237591 followed by the same elements in reverse order.
 * elements in reverse order.
 * @author Gregory Morse
 */
public class A237593 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A237593() {
    super(Mode.PATH);
  }
}
