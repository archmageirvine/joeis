package irvine.oeis.a233;

import irvine.oeis.PalindromicPartitionCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A233321 Triangle read by rows: T(n,k) = number of palindromic partitions of n in which the largest part is equal to k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A233321 extends LambdaTriangle {

  /** Construct the sequence. */
  public A233321() {
    super(1, 1, 1, PalindromicPartitionCounts::exact);
  }
}
