package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278371
 * @author Gregory Morse
 */
public class A278371 extends ArraySelector {

  /** Construct the sequence. */
  public A278371() {
    super(1, new LexicographicMistakeArray(3, 3, false), 1, n -> new int[] {n, 7});
  }
}
