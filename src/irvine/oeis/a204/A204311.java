package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204311
 * @author Gregory Morse
 */
public class A204311 extends ArraySelector {

  /** Construct the sequence. */
  public A204311() {
    super(1, new MonochromaticLineArray(3, true, 1, 8), 1, n -> new int[] {n, 2});
  }
}
