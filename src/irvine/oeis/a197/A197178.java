package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197178 Number of n X 6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 2,2,1,0,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197178 extends ArraySelector {

  /** Construct the sequence. */
  public A197178() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 2, 1, 0, 0), 1, n -> new int[] {n, 6});
  }
}
