package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235967
 * @author Gregory Morse
 */
public class A235967 extends ArraySelector {

  /** Construct the sequence. */
  public A235967() {
    super(1, new RankedBlockColorArray(4, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 3}, true);
  }
}
