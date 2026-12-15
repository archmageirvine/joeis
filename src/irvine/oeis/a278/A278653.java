package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278653
 * @author Gregory Morse
 */
public class A278653 extends ArraySelector {

  /** Construct the sequence. */
  public A278653() {
    super(1, new LexicographicMistakeArray(3, 3, true), 1, n -> new int[] {n, 5});
  }
}
