package irvine.oeis.a259;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A259176 Triangle read by rows T(n,k) in which row n lists the odd-indexed terms of n-th row of triangle A237593.
 * @author Gregory Morse
 */
public class A259176 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A259176() {
    super(Mode.ODD_PATH);
  }
}
