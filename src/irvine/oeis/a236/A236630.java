package irvine.oeis.a236;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A236630 Irregular triangle T(n,k) of alternating sums of squares of entries in the rows in the triangle of A235791, read by rows.
 * A235791, read by rows.
 * @author Gregory Morse
 */
public class A236630 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A236630() {
    super(Mode.ALT_SQUARE);
  }
}
