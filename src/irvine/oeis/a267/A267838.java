package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267838 Number of 5 X n arrays containing n copies of 0..5-1 with every element equal to or 1 greater than any northeast neighbor modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267838 extends ArraySelector {

  /** Construct the sequence. */
  public A267838() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.NORTHEAST), 1, n -> new int[] {5, n});
  }
}
