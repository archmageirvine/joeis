package irvine.oeis.a250;

import irvine.oeis.MonotoneWindowSumArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A250601 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with nondecreasing sum of every three consecutive values in every row and column.
 * every row and column.
 * @author Gregory Morse
 */
public class A250601 extends LambdaArray {

  /** Construct the sequence. */
  public A250601() {
    super(1, 1, 1, -1, (n, k) -> MonotoneWindowSumArrays.count(n + 2, k + 2, 3, 2));
  }
}
