package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237682 Number of (n+1)X(5+1) 0..2 arrays colored with the upper median plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237682 extends ArraySelector {

  /** Construct the sequence. */
  public A237682() {
    super(1, new RankedBlockColorArray(3, -1, 1, 1, 0), 1, 1, n -> new int[] {n, 5}, true);
  }
}
