package irvine.oeis.a358;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A358492 Irregular triangle read by rows: T(n,k) is one half of the number of line segments of length 1 in the k-th antidiagonal of the Dyck path described in the n-th row of A237593.
 * k-th antidiagonal of the Dyck path described in the n-th row of A237593.
 * @author Gregory Morse
 */
public class A358492 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A358492() {
    super(Mode.ANTIDIAGONAL_EDGES);
  }
}
