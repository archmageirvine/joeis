package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278305
 * @author Gregory Morse
 */
public class A278305 extends ArraySelector {

  /** Construct the sequence. */
  public A278305() {
    super(1, new LexicographicMistakeArray(3, 1, false), 1, n -> new int[] {n, 4});
  }
}
