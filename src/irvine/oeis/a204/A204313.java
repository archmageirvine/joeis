package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204313
 * @author Gregory Morse
 */
public class A204313 extends ArraySelector {

  /** Construct the sequence. */
  public A204313() {
    super(1, new MonochromaticLineArray(3, true, 1, 8), 1, n -> new int[] {n, 4});
  }
}
