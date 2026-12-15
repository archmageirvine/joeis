package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204509
 * @author Gregory Morse
 */
public class A204509 extends ArraySelector {

  /** Construct the sequence. */
  public A204509() {
    super(1, new MonochromaticLineArray(3, true, 2, 8), 1, n -> new int[] {n, 4});
  }
}
