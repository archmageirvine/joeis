package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278803
 * @author Gregory Morse
 */
public class A278803 extends ArraySelector {

  /** Construct the sequence. */
  public A278803() {
    super(1, new LexicographicMistakeArray(3, 0, true), 1, n -> new int[] {n, 4});
  }
}
