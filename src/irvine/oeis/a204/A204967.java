package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204967
 * @author Gregory Morse
 */
public class A204967 extends ArraySelector {

  /** Construct the sequence. */
  public A204967() {
    super(1, new MonochromaticLineArray(2, true, 2, 8), 1, n -> new int[] {n, 4});
  }
}
