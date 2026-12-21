package irvine.oeis.a161;

import irvine.oeis.PermutationFixedPoints;
import irvine.oeis.triangle.LambdaTable;

/**
 * A161134 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having exactly k even fixed points (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A161134 extends LambdaTable {

  /** Construct the sequence. */
  public A161134() {
    super(0, 0, r -> new Integer[] {0, r / 2}, (n, k) -> PermutationFixedPoints.parity(n, k, n / 2));
  }
}
