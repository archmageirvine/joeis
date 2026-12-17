package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221104 Number of nX3 arrays of occupancy after each element moves to some king-move neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221104 extends ArraySelector {

  /** Construct the sequence. */
  public A221104() {
    super(1, new SwapFreeOccupancies(true, true, true, 8), 1, 1, n -> new int[] {n, 3}, true);
  }
}
