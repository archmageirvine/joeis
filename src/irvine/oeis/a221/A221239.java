package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221239 Number of nX5 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221239 extends ArraySelector {

  /** Construct the sequence. */
  public A221239() {
    super(1, new SwapFreeOccupancies(true, false, true, 8), 1, 1, n -> new int[] {n, 5}, true);
  }
}
