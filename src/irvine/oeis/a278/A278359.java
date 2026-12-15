package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278359
 * @author Gregory Morse
 */
public class A278359 extends ArraySelector {

  /** Construct the sequence. */
  public A278359() {
    super(1, new LexicographicMistakeArray(2, 1, false), 1, n -> new int[] {n, 4});
  }
}
