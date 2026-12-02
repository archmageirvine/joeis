package irvine.oeis.a196;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A196717 Number of nX7 0..4 arrays with each element x equal to the number its horizontal and vertical neighbors equal to 4,0,2,1,3 for x=0,1,2,3,4.
 * @author Gregory Morse
 */
public class A196717 extends ArraySelector {

  /** Construct the sequence. */
  public A196717() {
    super(1, new NeighborColorCountArray(1, 1, 1, 4, 0, 2, 1, 3), 1, n -> new int[] {n, 7});
  }
}
