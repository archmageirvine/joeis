package irvine.oeis.a198;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198181 Number of nX4 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 0,2,1,0,0 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198181 extends ArraySelector {

  /** Construct the sequence. */
  public A198181() {
    super(1, new NeighborColorCountArray(1, 1, 1, 0, 2, 1, 0, 0), 1, n -> new int[] {n, 4});
  }
}
