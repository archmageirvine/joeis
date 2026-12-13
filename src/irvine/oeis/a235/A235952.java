package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235952
 * @author Gregory Morse
 */
public class A235952 extends ArraySelector {

  /** Construct the sequence. */
  public A235952() {
    super(1, new RankedBlockColorArray(3, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 6}, true);
  }
}
