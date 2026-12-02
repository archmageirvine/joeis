package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196972 Number of n X 6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 4,3,0,2,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196972 extends ArraySelector {

  /** Construct the sequence. */
  public A196972() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 0, 2, 1), 1, n -> new int[] {n, 6});
  }
}
