package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278550
 * @author Gregory Morse
 */
public class A278550 extends ArraySelector {

  /** Construct the sequence. */
  public A278550() {
    super(1, new LexicographicMistakeArray(4, 2, false), 1, n -> new int[] {n, 4});
  }
}
