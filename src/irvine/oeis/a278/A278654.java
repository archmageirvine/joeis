package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278654
 * @author Gregory Morse
 */
public class A278654 extends ArraySelector {

  /** Construct the sequence. */
  public A278654() {
    super(1, new LexicographicMistakeArray(3, 3, true), 1, n -> new int[] {n, 6});
  }
}
