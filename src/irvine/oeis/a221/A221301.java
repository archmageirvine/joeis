package irvine.oeis.a221;

import irvine.oeis.triangle.ArraySelector;

/**
 * A221301 Number of nX6 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221301 extends ArraySelector {

  /** Construct the sequence. */
  public A221301() {
    super(1, new A221303(), 1, 1, n -> new int[] {n, 6}, true);
  }
}
