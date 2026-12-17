package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217226 Number of nX6 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A217226 extends ArraySelector {

  /** Construct the sequence. */
  public A217226() {
    super(1, new SwapFreeOccupancies(true, false, false, 2), 1, 1, n -> new int[] {n, 6}, true);
  }
}
