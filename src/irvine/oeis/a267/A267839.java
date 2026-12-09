package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267839 Number of 6Xn arrays containing n copies of 0..6-1 with every element equal to or 1 greater than any northeast neighbor modulo 6 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267839 extends ArraySelector {

  /** Construct the sequence. */
  public A267839() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.NORTHEAST), 1, n -> new int[] {6, n});
  }
}
