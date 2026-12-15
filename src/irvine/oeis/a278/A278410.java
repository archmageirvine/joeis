package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278410
 * @author Gregory Morse
 */
public class A278410 extends ArraySelector {

  /** Construct the sequence. */
  public A278410() {
    super(1, new LexicographicMistakeArray(3, 2, false), 1, n -> new int[] {n, 4});
  }
}
