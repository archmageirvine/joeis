package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197041 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,2,0,1,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197041 extends ArraySelector {

  /** Construct the sequence. */
  public A197041() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 2, 0, 1, 3), 1, n -> new int[] {n, n});
  }
}
