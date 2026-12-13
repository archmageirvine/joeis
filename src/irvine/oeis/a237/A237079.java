package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237079
 * @author Gregory Morse
 */
public class A237079 extends ArraySelector {

  /** Construct the sequence. */
  public A237079() {
    super(1, new RankedBlockColorArray(3, 1, -1, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
