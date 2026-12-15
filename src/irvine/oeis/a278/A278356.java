package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278356
 * @author Gregory Morse
 */
public class A278356 extends ArraySelector {

  /** Construct the sequence. */
  public A278356() {
    super(1, new LexicographicMistakeArray(2, 1, false), 1, n -> new int[] {n, n});
  }
}
