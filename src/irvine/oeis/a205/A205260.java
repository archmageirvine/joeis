package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205260
 * @author Gregory Morse
 */
public class A205260 extends ArraySelector {

  /** Construct the sequence. */
  public A205260() {
    super(1, new MonochromaticLineArray(2, true, 1, 8), 1, n -> new int[] {n, 4});
  }
}
