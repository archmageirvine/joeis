package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237181
 * @author Gregory Morse
 */
public class A237181 extends ArraySelector {

  /** Construct the sequence. */
  public A237181() {
    super(1, new RankedBlockColorArray(3, 1, -1, 0, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
