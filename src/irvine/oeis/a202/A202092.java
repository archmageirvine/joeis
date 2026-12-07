package irvine.oeis.a202;

import irvine.oeis.DistanceTwoBinaryGrid;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202092 Number of (n+2) X (n+2) binary arrays avoiding patterns 001 and 011 in rows and columns.
 * @author Gregory Morse
 */
public class A202092 extends ArraySelector {

  /** Construct the sequence. */
  public A202092() {
    super(1, new DistanceTwoBinaryGrid(1, 1, 1, true, true), 1, n -> new int[] {n + 2, n + 2});
  }
}
