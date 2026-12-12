package irvine.oeis.a359;

import irvine.oeis.base.GridCrossingArray;
import irvine.oeis.base.GridCrossingCounts;

/**
 * A359576 Array read by antidiagonals: T(m,n) is the number of m X n binary arrays with a path of adjacent 1's from top row to bottom row.
 * @author Gregory Morse
 */
public class A359576 extends GridCrossingArray {

  /** Construct the sequence. */
  public A359576() {
    super(GridCrossingCounts.Mode.ONES);
  }
}
