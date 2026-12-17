package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221117 Number of 5Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221117 extends ArraySelector {

  /** Construct the sequence. */
  public A221117() {
    super(1, new SwapFreeOccupancies(false, false, true, 8), 1, 1, n -> new int[] {5, n}, true);
  }
}
