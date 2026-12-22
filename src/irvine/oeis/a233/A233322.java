package irvine.oeis.a233;

import irvine.oeis.PalindromicPartitionCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A233322 Triangle read by rows: T(n,k) = number of palindromic partitions of n in which no part exceeds k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A233322 extends LambdaTriangle {

  /** Construct the sequence. */
  public A233322() {
    super(1, 1, 1, PalindromicPartitionCounts::atMost);
  }
}
