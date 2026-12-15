package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278733
 * @author Gregory Morse
 */
public class A278733 extends ArraySelector {

  /** Construct the sequence. */
  public A278733() {
    super(1, new LexicographicMistakeArray(4, 1, true), 1, n -> new int[] {n, 7});
  }
}
