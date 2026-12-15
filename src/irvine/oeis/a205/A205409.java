package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205409
 * @author Gregory Morse
 */
public class A205409 extends ArraySelector {

  /** Construct the sequence. */
  public A205409() {
    super(1, new MonochromaticLineArray(3, false, 2, 2), 1, n -> new int[] {n, 2});
  }
}
