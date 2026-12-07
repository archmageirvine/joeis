package irvine.oeis.a197;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197358 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,1,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A197358 extends ArraySelector {

  /** Construct the sequence. */
  public A197358() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 1, 1, 1), 1, n -> new int[] {n, n});
  }
}
