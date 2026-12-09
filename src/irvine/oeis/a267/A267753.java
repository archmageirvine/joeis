package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267753 Number of 5Xn arrays containing n copies of 0..5-1 with every element equal to or 1 greater than any north neighbor modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267753 extends ArraySelector {

  /** Construct the sequence. */
  public A267753() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.NORTH), 1, n -> new int[] {5, n});
  }
}
