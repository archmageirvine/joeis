package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278894
 * @author Gregory Morse
 */
public class A278894 extends ArraySelector {

  /** Construct the sequence. */
  public A278894() {
    super(1, new LexicographicMistakeArray(4, 3, true), 1, n -> new int[] {n, 6});
  }
}
