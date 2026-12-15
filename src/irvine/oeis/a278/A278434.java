package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278434
 * @author Gregory Morse
 */
public class A278434 extends ArraySelector {

  /** Construct the sequence. */
  public A278434() {
    super(1, new LexicographicMistakeArray(4, 1, false), 1, n -> new int[] {n, 6});
  }
}
