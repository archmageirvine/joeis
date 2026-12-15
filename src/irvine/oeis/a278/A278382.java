package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278382
 * @author Gregory Morse
 */
public class A278382 extends ArraySelector {

  /** Construct the sequence. */
  public A278382() {
    super(1, new LexicographicMistakeArray(2, 3, false), 1, n -> new int[] {n, 5});
  }
}
