package irvine.oeis.a221;

import irvine.oeis.triangle.ArraySelector;

/**
 * A221327 Number of nX7 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221327 extends ArraySelector {

  /** Construct the sequence. */
  public A221327() {
    super(1, new A221328(), 1, 1, n -> new int[] {n, 7}, true);
  }
}
