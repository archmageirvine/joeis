package irvine.oeis.a198;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198149 Number of n X n 0..4 arrays with each element x equal to the number of its horizontal and vertical neighbors equal to 4,3,0,1,1 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A198149 extends ArraySelector {

  /** Construct the sequence. */
  public A198149() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 3, 0, 1, 1), 1, n -> new int[] {n, n});
  }
}
