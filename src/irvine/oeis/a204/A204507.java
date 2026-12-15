package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204507
 * @author Gregory Morse
 */
public class A204507 extends ArraySelector {

  /** Construct the sequence. */
  public A204507() {
    super(1, new MonochromaticLineArray(3, true, 2, 8), 1, n -> new int[] {n, 2});
  }
}
