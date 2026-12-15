package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278796
 * @author Gregory Morse
 */
public class A278796 extends ArraySelector {

  /** Construct the sequence. */
  public A278796() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 5});
  }
}
