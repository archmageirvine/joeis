package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229771
 * @author Gregory Morse
 */
public class A229771 extends ArraySelector {

  /** Construct the sequence. */
  public A229771() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, n});
  }
}
