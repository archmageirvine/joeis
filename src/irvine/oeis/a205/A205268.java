package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205268
 * @author Gregory Morse
 */
public class A205268 extends ArraySelector {

  /** Construct the sequence. */
  public A205268() {
    super(1, new MonochromaticLineArray(2, false, 1, 7), 1, n -> new int[] {n, 3});
  }
}
