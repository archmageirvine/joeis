package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278675
 * @author Gregory Morse
 */
public class A278675 extends ArraySelector {

  /** Construct the sequence. */
  public A278675() {
    super(1, new LexicographicMistakeArray(2, 1, true), 1, n -> new int[] {n, 7});
  }
}
