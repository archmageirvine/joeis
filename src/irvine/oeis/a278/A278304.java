package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278304
 * @author Gregory Morse
 */
public class A278304 extends ArraySelector {

  /** Construct the sequence. */
  public A278304() {
    super(1, new LexicographicMistakeArray(3, 1, false), 1, n -> new int[] {n, 3});
  }
}
