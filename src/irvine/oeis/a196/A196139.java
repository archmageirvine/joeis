package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196139 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,0,4,1,2 for x=0,1,2,3,4.
 * neighbors equal to 3,0,4,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196139 extends ArraySelector {

  /** Construct the sequence. */
  public A196139() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 0, 4, 1, 2), 1, n -> new int[] {n, n});
  }
}
