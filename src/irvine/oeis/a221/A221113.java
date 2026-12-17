package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221113 Number of nX7 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221113 extends ArraySelector {

  /** Construct the sequence. */
  public A221113() {
    super(1, new SwapFreeOccupancies(false, false, true, 8), 1, 1, n -> new int[] {n, 7}, true);
  }
}
