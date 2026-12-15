package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278630
 * @author Gregory Morse
 */
public class A278630 extends ArraySelector {

  /** Construct the sequence. */
  public A278630() {
    super(1, new LexicographicMistakeArray(3, 2, true), 1, n -> new int[] {n, 4});
  }
}
