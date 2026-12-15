package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205259
 * @author Gregory Morse
 */
public class A205259 extends ArraySelector {

  /** Construct the sequence. */
  public A205259() {
    super(1, new MonochromaticLineArray(2, true, 1, 8), 1, n -> new int[] {n, 3});
  }
}
