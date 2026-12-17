package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221399 Number of nX5 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221399 extends ArraySelector {

  /** Construct the sequence. */
  public A221399() {
    super(1, new SwapFreeOccupancies(false, true, true, 2), 1, 1, n -> new int[] {n, 5}, true);
  }
}
