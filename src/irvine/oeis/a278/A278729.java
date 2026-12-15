package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278729
 * @author Gregory Morse
 */
public class A278729 extends ArraySelector {

  /** Construct the sequence. */
  public A278729() {
    super(1, new LexicographicMistakeArray(4, 1, true), 1, n -> new int[] {n, 3});
  }
}
