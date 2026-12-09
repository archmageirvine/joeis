package irvine.oeis.a341;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A341970 Irregular triangle read by rows of the indices of the entries of 1's in the corresponding rows in A237048.
 * A237048.
 * @author Gregory Morse
 */
public class A341970 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A341970() {
    super(Mode.ACTIVE_COLUMNS);
  }
}
