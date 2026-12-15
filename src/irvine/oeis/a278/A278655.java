package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278655
 * @author Gregory Morse
 */
public class A278655 extends ArraySelector {

  /** Construct the sequence. */
  public A278655() {
    super(1, new LexicographicMistakeArray(3, 3, true), 1, n -> new int[] {n, 7});
  }
}
