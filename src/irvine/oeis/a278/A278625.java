package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278625
 * @author Gregory Morse
 */
public class A278625 extends ArraySelector {

  /** Construct the sequence. */
  public A278625() {
    super(1, new LexicographicMistakeArray(3, 1, true), 1, n -> new int[] {n, 6});
  }
}
