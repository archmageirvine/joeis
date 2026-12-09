package irvine.oeis.a341;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A341971 Irregular triangle read by rows in which row n lists the values in row n of A235791 whose indices are in row n of A341970; a number is signed when its index is even.
 * row n of A341970; a number is signed when its index is even.
 * @author Gregory Morse
 */
public class A341971 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A341971() {
    super(Mode.SIGNED_STARTS);
  }
}
