package irvine.oeis.a195;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A195970 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 2,0,1,3,4 for x=0,1,2,3,4.
 * neighbors equal to 2,0,1,3,4 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A195970 extends ArraySelector {

  /** Construct the sequence. */
  public A195970() {
    super(1, new NeighborColorCountArray(1, 1, 1, 2, 0, 1), 1, n -> new int[] {n, n});
  }
}
