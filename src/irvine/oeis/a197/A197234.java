package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197234 Number of nX7 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 4,3,0,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197234 extends ArraySelector {

  /** Construct the sequence. */
  public A197234() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 0, 1, 2), 1, n -> new int[] {n, 7});
  }
}
