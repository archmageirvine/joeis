package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204537
 * @author Gregory Morse
 */
public class A204537 extends ArraySelector {

  /** Construct the sequence. */
  public A204537() {
    super(1, new MonochromaticLineArray(4, false, 2, 2), 1, n -> new int[] {n, 4});
  }
}
