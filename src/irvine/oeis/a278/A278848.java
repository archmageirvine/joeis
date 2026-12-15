package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278848
 * @author Gregory Morse
 */
public class A278848 extends ArraySelector {

  /** Construct the sequence. */
  public A278848() {
    super(1, new LexicographicMistakeArray(2, 3, true), 1, n -> new int[] {n, n});
  }
}
