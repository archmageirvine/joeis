package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278673
 * @author Gregory Morse
 */
public class A278673 extends ArraySelector {

  /** Construct the sequence. */
  public A278673() {
    super(1, new LexicographicMistakeArray(2, 1, true), 1, n -> new int[] {n, 5});
  }
}
