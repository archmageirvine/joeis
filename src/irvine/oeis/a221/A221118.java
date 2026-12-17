package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221118 Number of 6Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221118 extends ArraySelector {

  /** Construct the sequence. */
  public A221118() {
    super(1, new SwapFreeOccupancies(false, false, true, 8), 1, 1, n -> new int[] {6, n}, true);
  }
}
