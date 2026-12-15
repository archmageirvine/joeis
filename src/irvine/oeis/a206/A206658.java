package irvine.oeis.a206;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206658
 * @author Gregory Morse
 */
public class A206658 extends ArraySelector {

  /** Construct the sequence. */
  public A206658() {
    super(1, new MonochromaticLineArray(2, false, 2, 2), 1, n -> new int[] {n, 7});
  }
}
