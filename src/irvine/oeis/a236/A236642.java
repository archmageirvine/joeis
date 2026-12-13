package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236642
 * @author Gregory Morse
 */
public class A236642 extends ArraySelector {

  /** Construct the sequence. */
  public A236642() {
    super(1, new RankedBlockColorArray(3, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
