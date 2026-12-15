package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278413
 * @author Gregory Morse
 */
public class A278413 extends ArraySelector {

  /** Construct the sequence. */
  public A278413() {
    super(1, new LexicographicMistakeArray(3, 2, false), 1, n -> new int[] {n, 7});
  }
}
