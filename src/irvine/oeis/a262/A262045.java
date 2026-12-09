package irvine.oeis.a262;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A262045 Irregular triangle read by rows in which row n lists the elements of row n of A249223 and then the elements of the same row in reverse order.
 * elements of the same row in reverse order.
 * @author Gregory Morse
 */
public class A262045 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A262045() {
    super(Mode.WIDTH_PATH);
  }
}
