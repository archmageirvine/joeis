package irvine.oeis.a339;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A339575 Triangle read by rows: T(n,k) is the number of cells in the k-th row of the diagram constructed in the fourth quadrant with the Dyck path described in the n-th row of A237593, 1 &lt;= k &lt;= n.
 * fourth quadrant with the Dyck path described in the n-th row of A237593, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A339575 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A339575() {
    super(Mode.VERTICAL_BARS);
  }
}
