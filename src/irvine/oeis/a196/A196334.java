package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196334 Number of nX5 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 4,0,3,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196334 extends ArraySelector {

  /** Construct the sequence. */
  public A196334() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 0, 3, 1, 2), 1, n -> new int[] {n, 5});
  }
}
