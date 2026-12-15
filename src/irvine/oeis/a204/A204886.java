package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204886
 * @author Gregory Morse
 */
public class A204886 extends ArraySelector {

  /** Construct the sequence. */
  public A204886() {
    super(1, new MonochromaticLineArray(3, false, 1, 7), 1, n -> new int[] {n, 2});
  }
}
