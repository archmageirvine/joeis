package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278431
 * @author Gregory Morse
 */
public class A278431 extends ArraySelector {

  /** Construct the sequence. */
  public A278431() {
    super(1, new LexicographicMistakeArray(4, 1, false), 1, n -> new int[] {n, 3});
  }
}
