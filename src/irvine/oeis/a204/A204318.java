package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204318
 * @author Gregory Morse
 */
public class A204318 extends ArraySelector {

  /** Construct the sequence. */
  public A204318() {
    super(1, new MonochromaticLineArray(4, true, 2, 8), 1, n -> new int[] {n, 3});
  }
}
