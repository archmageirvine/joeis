package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221391 Number of 5Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221391 extends ArraySelector {

  /** Construct the sequence. */
  public A221391() {
    super(1, new SwapFreeOccupancies(false, false, true, 2), 1, 1, n -> new int[] {5, n}, true);
  }
}
