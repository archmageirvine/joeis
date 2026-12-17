package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221354 Number of 4 X n arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221354 extends ArraySelector {

  /** Construct the sequence. */
  public A221354() {
    super(1, new SwapFreeOccupancies(false, true, true, 8), 1, 1, n -> new int[] {4, n}, true);
  }
}
