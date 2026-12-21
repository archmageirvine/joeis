package irvine.oeis.a161;

import irvine.oeis.PermutationFixedPoints;
import irvine.oeis.triangle.LambdaTable;

/**
 * A161133 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having exactly k odd fixed points (0 &lt;= k &lt;= ceiling(n/2)).
 * @author Gregory Morse
 */
public class A161133 extends LambdaTable {

  /** Construct the sequence. */
  public A161133() {
    super(0, 0, r -> new Integer[] {0, (r + 1) / 2}, (n, k) -> PermutationFixedPoints.parity(n, k,
            (n + 1) / 2));
  }
}
