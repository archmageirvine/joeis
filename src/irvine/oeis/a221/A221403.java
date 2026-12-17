package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221403 Number of 4 X n arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221403 extends ArraySelector {

  /** Construct the sequence. */
  public A221403() {
    super(1, new SwapFreeOccupancies(false, true, true, 2), 1, 1, n -> new int[] {4, n}, true);
  }
}
