package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278805
 * @author Gregory Morse
 */
public class A278805 extends ArraySelector {

  /** Construct the sequence. */
  public A278805() {
    super(1, new LexicographicMistakeArray(3, 0, true), 1, n -> new int[] {n, 6});
  }
}
