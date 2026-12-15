package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278623
 * @author Gregory Morse
 */
public class A278623 extends ArraySelector {

  /** Construct the sequence. */
  public A278623() {
    super(1, new LexicographicMistakeArray(3, 1, true), 1, n -> new int[] {n, 4});
  }
}
