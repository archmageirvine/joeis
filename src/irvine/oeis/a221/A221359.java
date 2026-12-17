package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221359 Number of nX4 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221359 extends ArraySelector {

  /** Construct the sequence. */
  public A221359() {
    super(1, new SwapFreeOccupancies(true, false, true, 2), 1, 1, n -> new int[] {n, 4}, true);
  }
}
