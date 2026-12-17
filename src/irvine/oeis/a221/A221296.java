package irvine.oeis.a221;

import irvine.oeis.triangle.ArraySelector;

/**
 * A221296 Number of n X n arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221296 extends ArraySelector {

  /** Construct the sequence. */
  public A221296() {
    super(1, new A221303(), 1, 1, n -> new int[] {n, n}, true);
  }
}
