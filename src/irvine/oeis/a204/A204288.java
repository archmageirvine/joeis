package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204288
 * @author Gregory Morse
 */
public class A204288 extends ArraySelector {

  /** Construct the sequence. */
  public A204288() {
    super(1, new MonochromaticLineArray(4, true, 2, 2), 1, n -> new int[] {n, 4});
  }
}
