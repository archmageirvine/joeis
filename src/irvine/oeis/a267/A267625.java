package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A267625 Number of nX2 arrays containing 2 copies of 0..n-1 with every element equal to or 1 greater than any west neighbor modulo n and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267625 extends ArraySelector {

  /** Construct the sequence. */
  public A267625() {
    super(1, new BalancedNeighborPathArray(BalancedNeighborPathArray.Direction.WEST), 1, n -> new int[] {n, 2});
  }
}
