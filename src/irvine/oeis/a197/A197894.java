package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197894 Number of nX6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 3,3,0,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197894 extends ArraySelector {

  /** Construct the sequence. */
  public A197894() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 3, 0, 1, 1), 1, n -> new int[] {n, 6});
  }
}
