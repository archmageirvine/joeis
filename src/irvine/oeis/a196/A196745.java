package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196745 Number of n X 7 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 2,3,1,0,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196745 extends ArraySelector {

  /** Construct the sequence. */
  public A196745() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 3, 1, 0, 4), 1, n -> new int[] {n, 7});
  }
}
