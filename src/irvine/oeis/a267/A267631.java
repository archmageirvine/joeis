package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267631 Number of 5Xn arrays containing n copies of 0..5-1 with every element equal to or 1 greater than any west neighbor modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267631 extends ArraySelector {

  /** Construct the sequence. */
  public A267631() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.WEST), 1, n -> new int[] {5, n});
  }
}
