package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204882
 * @author Gregory Morse
 */
public class A204882 extends ArraySelector {

  /** Construct the sequence. */
  public A204882() {
    super(1, new MonochromaticLineArray(4, false, 1, 1), 1, n -> new int[] {n, 3});
  }
}
