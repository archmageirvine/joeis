package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221116 Number of 4Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221116 extends ArraySelector {

  /** Construct the sequence. */
  public A221116() {
    super(1, new SwapFreeOccupancies(false, false, true, 8), 1, 1, n -> new int[] {4, n}, true);
  }
}
