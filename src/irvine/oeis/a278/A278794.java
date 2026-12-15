package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278794
 * @author Gregory Morse
 */
public class A278794 extends ArraySelector {

  /** Construct the sequence. */
  public A278794() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 3});
  }
}
