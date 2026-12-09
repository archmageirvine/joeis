package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267837 Number of 4Xn arrays containing n copies of 0..4-1 with every element equal to or 1 greater than any northeast neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267837 extends ArraySelector {

  /** Construct the sequence. */
  public A267837() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.NORTHEAST), 1, n -> new int[] {4, n});
  }
}
