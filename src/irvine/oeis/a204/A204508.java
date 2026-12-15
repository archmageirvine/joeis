package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204508
 * @author Gregory Morse
 */
public class A204508 extends ArraySelector {

  /** Construct the sequence. */
  public A204508() {
    super(1, new MonochromaticLineArray(3, true, 2, 8), 1, n -> new int[] {n, 3});
  }
}
