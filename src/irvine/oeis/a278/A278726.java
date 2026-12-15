package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278726
 * @author Gregory Morse
 */
public class A278726 extends ArraySelector {

  /** Construct the sequence. */
  public A278726() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 7});
  }
}
