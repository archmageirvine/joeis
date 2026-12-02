package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196705 Number of n X 6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 3,1,0,4,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196705 extends ArraySelector {

  /** Construct the sequence. */
  public A196705() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 1, 0, 4, 2), 1, n -> new int[] {n, 6});
  }
}
