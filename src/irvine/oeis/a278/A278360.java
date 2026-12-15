package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278360
 * @author Gregory Morse
 */
public class A278360 extends ArraySelector {

  /** Construct the sequence. */
  public A278360() {
    super(1, new LexicographicMistakeArray(2, 1, false), 1, n -> new int[] {n, 5});
  }
}
