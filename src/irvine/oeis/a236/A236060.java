package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236060
 * @author Gregory Morse
 */
public class A236060 extends ArraySelector {

  /** Construct the sequence. */
  public A236060() {
    super(1, new RankedBlockColorArray(3, -1, 0, 1, 0), 1, 1, n -> new int[] {n, 3}, true);
  }
}
