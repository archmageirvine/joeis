package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204950
 * @author Gregory Morse
 */
public class A204950 extends ArraySelector {

  /** Construct the sequence. */
  public A204950() {
    super(1, new MonochromaticLineArray(3, true, 2, 2), 1, n -> new int[] {n, 4});
  }
}
