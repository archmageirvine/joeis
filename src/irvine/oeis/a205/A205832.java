package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205832 Number of (n+1)X5 0..2 arrays with the number of clockwise edge increases in every 2X2 subblock equal to two.
 * @author Gregory Morse
 */
public class A205832 extends ArraySelector {

  /** Construct the sequence. */
  public A205832() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO), 1, 1, n -> new int[] {n, 4}, true);
  }
}
