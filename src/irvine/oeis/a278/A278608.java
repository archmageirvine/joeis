package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278608
 * @author Gregory Morse
 */
public class A278608 extends ArraySelector {

  /** Construct the sequence. */
  public A278608() {
    super(1, new LexicographicMistakeArray(4, 3, false), 1, n -> new int[] {n, 5});
  }
}
