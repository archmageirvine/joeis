package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278890
 * @author Gregory Morse
 */
public class A278890 extends ArraySelector {

  /** Construct the sequence. */
  public A278890() {
    super(1, new LexicographicMistakeArray(4, 3, true), 1, n -> new int[] {n, 2});
  }
}
