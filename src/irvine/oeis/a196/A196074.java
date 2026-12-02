package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196074 Number of n X 4 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 0,3,2,1,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196074 extends ArraySelector {

  /** Construct the sequence. */
  public A196074() {
    super(1, new NeighborColorCountArray(1, 1, 1, 0, 3, 2, 1, 4), 1, n -> new int[] {n, 4});
  }
}
