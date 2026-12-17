package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221353 Number of 3Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221353 extends ArraySelector {

  /** Construct the sequence. */
  public A221353() {
    super(1, new SwapFreeOccupancies(false, true, true, 8), 1, 1, n -> new int[] {3, n}, true);
  }
}
