package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221349 Number of nX4 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221349 extends ArraySelector {

  /** Construct the sequence. */
  public A221349() {
    super(1, new SwapFreeOccupancies(false, true, true, 8), 1, 1, n -> new int[] {n, 4}, true);
  }
}
