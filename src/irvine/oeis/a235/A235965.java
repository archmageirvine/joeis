package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235965 Number of (n+1)X(1+1) 0..3 arrays colored with the upper median value of each 2X2 subblock.
 * @author Gregory Morse
 */
public class A235965 extends ArraySelector {

  /** Construct the sequence. */
  public A235965() {
    super(1, new RankedBlockColorArray(4, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
