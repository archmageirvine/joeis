package irvine.oeis.a379;

import irvine.oeis.ProgressionPartitionRows;

/**
 * A379634 Irregular triangle read by rows in which row n lists the odd divisors of n ordered as the mirror of A261697.
 * A261697.
 * @author Gregory Morse
 */
public class A379634 extends ProgressionPartitionRows {

  /** Construct the sequence. */
  public A379634() {
    super(1, Row.ODD_DIVISORS);
  }
}
