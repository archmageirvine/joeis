package irvine.oeis.a250;

import irvine.oeis.MonotoneWindowSumArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A250432 T(n,k) = Number of (n+1) X (k+1) 0..1 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * every row and column.
 * @author Gregory Morse
 */
public class A250432 extends LambdaArray {

  /** Construct the sequence. */
  public A250432() {
    super(1, 1, 1, -1, (n, k) -> MonotoneWindowSumArrays.count(n + 1, k + 1, 2, 1));
  }
}
