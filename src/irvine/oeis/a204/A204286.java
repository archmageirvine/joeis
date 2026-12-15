package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204286
 * @author Gregory Morse
 */
public class A204286 extends ArraySelector {

  /** Construct the sequence. */
  public A204286() {
    super(1, new MonochromaticLineArray(4, true, 2, 2), 1, n -> new int[] {n, 2});
  }
}
