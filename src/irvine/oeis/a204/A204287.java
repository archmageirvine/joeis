package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204287
 * @author Gregory Morse
 */
public class A204287 extends ArraySelector {

  /** Construct the sequence. */
  public A204287() {
    super(1, new MonochromaticLineArray(4, true, 2, 2), 1, n -> new int[] {n, 3});
  }
}
