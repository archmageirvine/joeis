package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221386 Number of nX6 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221386 extends ArraySelector {

  /** Construct the sequence. */
  public A221386() {
    super(1, new SwapFreeOccupancies(false, false, true, 2), 1, 1, n -> new int[] {n, 6}, true);
  }
}
