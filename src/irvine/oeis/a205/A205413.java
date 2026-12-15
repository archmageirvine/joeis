package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205413
 * @author Gregory Morse
 */
public class A205413 extends ArraySelector {

  /** Construct the sequence. */
  public A205413() {
    super(1, new MonochromaticLineArray(3, false, 2, 2), 1, n -> new int[] {n, 6});
  }
}
