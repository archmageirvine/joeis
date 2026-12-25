package irvine.oeis.a129;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A129129 Irregular triangle T(n,k) read by rows: Heinz numbers of the integer partitions of n in graded reverse-lexicographic order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A129129 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A129129() {
    super(0, Order.DESCENDING_PARTS, 0, -1, p -> true);
  }
}
