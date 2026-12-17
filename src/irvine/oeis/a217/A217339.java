package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217339 Number of n X n arrays of occupancy after each element moves to some horizontal or vertical neighbor but without 2-loops.
 * @author Gregory Morse
 */
public class A217339 extends ArraySelector {

  /** Construct the sequence. */
  public A217339() {
    super(1, new SwapFreeOccupancies(true, false, false, 8), 1, 1, n -> new int[] {n, n}, true);
  }
}
