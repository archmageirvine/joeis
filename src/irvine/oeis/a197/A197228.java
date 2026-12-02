package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197228 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,0,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197228 extends ArraySelector {

  /** Construct the sequence. */
  public A197228() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 0, 1, 2), 1, n -> new int[] {n, n});
  }
}
