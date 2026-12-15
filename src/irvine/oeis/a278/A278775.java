package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278775
 * @author Gregory Morse
 */
public class A278775 extends ArraySelector {

  /** Construct the sequence. */
  public A278775() {
    super(1, new LexicographicMistakeArray(2, 2, true), 1, n -> new int[] {n, 5});
  }
}
