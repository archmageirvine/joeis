package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278723
 * @author Gregory Morse
 */
public class A278723 extends ArraySelector {

  /** Construct the sequence. */
  public A278723() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 4});
  }
}
