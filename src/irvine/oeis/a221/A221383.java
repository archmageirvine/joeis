package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221383 Number of n X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221383 extends ArraySelector {

  /** Construct the sequence. */
  public A221383() {
    super(1, new SwapFreeOccupancies(false, false, true, 2), 1, 1, n -> new int[] {n, n}, true);
  }
}
