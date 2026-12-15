package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278307
 * @author Gregory Morse
 */
public class A278307 extends ArraySelector {

  /** Construct the sequence. */
  public A278307() {
    super(1, new LexicographicMistakeArray(3, 1, false), 1, n -> new int[] {n, 6});
  }
}
