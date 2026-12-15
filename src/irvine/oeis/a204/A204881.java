package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204881
 * @author Gregory Morse
 */
public class A204881 extends ArraySelector {

  /** Construct the sequence. */
  public A204881() {
    super(1, new MonochromaticLineArray(4, false, 1, 1), 1, n -> new int[] {n, 2});
  }
}
