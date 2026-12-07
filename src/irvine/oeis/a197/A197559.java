package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197559 Number of nX6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 4,3,0,2,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197559 extends ArraySelector {

  /** Construct the sequence. */
  public A197559() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 0, 2, 2), 1, n -> new int[] {n, 6});
  }
}
