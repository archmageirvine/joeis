package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217225 Number of nX5 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A217225 extends ArraySelector {

  /** Construct the sequence. */
  public A217225() {
    super(1, new SwapFreeOccupancies(true, false, false, 2), 1, 1, n -> new int[] {n, 5}, true);
  }
}
