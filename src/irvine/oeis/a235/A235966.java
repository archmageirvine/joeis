package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235966
 * @author Gregory Morse
 */
public class A235966 extends ArraySelector {

  /** Construct the sequence. */
  public A235966() {
    super(1, new RankedBlockColorArray(4, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 2}, true);
  }
}
