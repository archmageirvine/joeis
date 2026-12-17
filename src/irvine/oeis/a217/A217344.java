package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217344 Number of nX6 arrays of occupancy after each element moves to some horizontal or vertical neighbor but without 2-loops.
 * @author Gregory Morse
 */
public class A217344 extends ArraySelector {

  /** Construct the sequence. */
  public A217344() {
    super(1, new SwapFreeOccupancies(true, false, false, 8), 1, 1, n -> new int[] {n, 6}, true);
  }
}
