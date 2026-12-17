package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217343 Number of n X 5 arrays of occupancy after each element moves to some horizontal or vertical neighbor but without 2-loops.
 * @author Gregory Morse
 */
public class A217343 extends ArraySelector {

  /** Construct the sequence. */
  public A217343() {
    super(1, new SwapFreeOccupancies(true, false, false, 8), 1, 1, n -> new int[] {n, 5}, true);
  }
}
