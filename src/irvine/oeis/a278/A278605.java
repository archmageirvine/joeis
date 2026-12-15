package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278605
 * @author Gregory Morse
 */
public class A278605 extends ArraySelector {

  /** Construct the sequence. */
  public A278605() {
    super(1, new LexicographicMistakeArray(4, 3, false), 1, n -> new int[] {n, 2});
  }
}
