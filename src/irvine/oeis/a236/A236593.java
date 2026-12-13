package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236593
 * @author Gregory Morse
 */
public class A236593 extends ArraySelector {

  /** Construct the sequence. */
  public A236593() {
    super(1, new RankedBlockColorArray(4, 0, 1, -1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
