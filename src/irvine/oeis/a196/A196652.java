package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196652 Number of n X 7 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 3,4,0,2,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196652 extends ArraySelector {

  /** Construct the sequence. */
  public A196652() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 4, 0, 2, 1), 1, n -> new int[] {n, 7});
  }
}
