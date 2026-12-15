package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278652
 * @author Gregory Morse
 */
public class A278652 extends ArraySelector {

  /** Construct the sequence. */
  public A278652() {
    super(1, new LexicographicMistakeArray(3, 3, true), 1, n -> new int[] {n, 4});
  }
}
