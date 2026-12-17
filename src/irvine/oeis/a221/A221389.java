package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221389 Number of 3 X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221389 extends ArraySelector {

  /** Construct the sequence. */
  public A221389() {
    super(1, new SwapFreeOccupancies(false, false, true, 2), 1, 1, n -> new int[] {3, n}, true);
  }
}
