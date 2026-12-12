package irvine.oeis.a359;

import irvine.oeis.base.GridCrossingArray;
import irvine.oeis.base.GridCrossingCounts;

/**
 * A359575 Array read by antidiagonals: T(m,n) is the number of m X n binary arrays with a path of adjacent 1's from upper right corner to lower left corner.
 * @author Gregory Morse
 */
public class A359575 extends GridCrossingArray {

  /** Construct the sequence. */
  public A359575() {
    super(GridCrossingCounts.Mode.CORNERS);
  }
}
