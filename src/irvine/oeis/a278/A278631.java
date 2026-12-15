package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278631
 * @author Gregory Morse
 */
public class A278631 extends ArraySelector {

  /** Construct the sequence. */
  public A278631() {
    super(1, new LexicographicMistakeArray(3, 2, true), 1, n -> new int[] {n, 5});
  }
}
