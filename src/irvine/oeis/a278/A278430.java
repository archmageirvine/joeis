package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278430
 * @author Gregory Morse
 */
public class A278430 extends ArraySelector {

  /** Construct the sequence. */
  public A278430() {
    super(1, new LexicographicMistakeArray(4, 1, false), 1, n -> new int[] {n, 2});
  }
}
