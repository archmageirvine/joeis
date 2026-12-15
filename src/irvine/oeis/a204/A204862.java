package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204862
 * @author Gregory Morse
 */
public class A204862 extends ArraySelector {

  /** Construct the sequence. */
  public A204862() {
    super(1, new MonochromaticLineArray(2, true, 2, 2), 1, n -> new int[] {n, 3});
  }
}
