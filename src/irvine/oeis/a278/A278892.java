package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278892
 * @author Gregory Morse
 */
public class A278892 extends ArraySelector {

  /** Construct the sequence. */
  public A278892() {
    super(1, new LexicographicMistakeArray(4, 3, true), 1, n -> new int[] {n, 4});
  }
}
