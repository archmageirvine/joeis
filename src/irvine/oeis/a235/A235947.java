package irvine.oeis.a235;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235947
 * @author Gregory Morse
 */
public class A235947 extends ArraySelector {

  /** Construct the sequence. */
  public A235947() {
    super(1, new RankedBlockColorArray(3, 0, 0, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
