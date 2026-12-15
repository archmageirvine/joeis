package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278549
 * @author Gregory Morse
 */
public class A278549 extends ArraySelector {

  /** Construct the sequence. */
  public A278549() {
    super(1, new LexicographicMistakeArray(4, 2, false), 1, n -> new int[] {n, 3});
  }
}
