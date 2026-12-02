package irvine.oeis.a198;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198183 Number of nX6 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 0,2,1,0,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198183 extends ArraySelector {

  /** Construct the sequence. */
  public A198183() {
    super(1, new NeighborColorCountArray(1, 1, 1, 0, 2, 1, 0, 0), 1, n -> new int[] {n, 6});
  }
}
