package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221340 Number of nX4 arrays of occupancy after each element moves to some king-move neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221340 extends ArraySelector {

  /** Construct the sequence. */
  public A221340() {
    super(1, new SwapFreeOccupancies(true, true, true, 2), 1, 1, n -> new int[] {n, 4}, true);
  }
}
