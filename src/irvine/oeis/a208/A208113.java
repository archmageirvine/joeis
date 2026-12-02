package irvine.oeis.a208;

import irvine.oeis.DistanceTwoBinaryGrid;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208113 Number of n X n 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A208113 extends ArraySelector {

  /** Construct the sequence. */
  public A208113() {
    super(1, new DistanceTwoBinaryGrid(1, 1, 1, false, true), 1, n -> new int[] {n, n});
  }
}
