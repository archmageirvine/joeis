package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221109 Number of n X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221109 extends ArraySelector {

  /** Construct the sequence. */
  public A221109() {
    super(1, new SwapFreeOccupancies(false, false, true, 8), 1, 1, n -> new int[] {n, n}, true);
  }
}
