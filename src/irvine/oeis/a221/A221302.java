package irvine.oeis.a221;

import irvine.oeis.triangle.ArraySelector;

/**
 * A221302 Number of n X 7 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221302 extends ArraySelector {

  /** Construct the sequence. */
  public A221302() {
    super(1, new A221303(), 1, 1, n -> new int[] {n, 7}, true);
  }
}
