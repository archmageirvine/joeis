package irvine.oeis.a262;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A262612 Triangle read by rows T(n,k) in which column k lists the partial sums of the k-th column of triangle A236104.
 * A236104.
 * @author Gregory Morse
 */
public class A262612 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A262612() {
    super(Mode.COLUMN_SQUARE_SUM);
  }
}
