package irvine.oeis.a198;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198012 Number of nX7 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 3,3,0,1,2 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198012 extends ArraySelector {

  /** Construct the sequence. */
  public A198012() {
    super(1, new NeighborColorCountArray(1, 1, 1, 3, 3, 0, 1, 2), 1, n -> new int[] {n, 7});
  }
}
