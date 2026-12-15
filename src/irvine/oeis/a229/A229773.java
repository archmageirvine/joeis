package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229773
 * @author Gregory Morse
 */
public class A229773 extends ArraySelector {

  /** Construct the sequence. */
  public A229773() {
    super(1, new LexicographicMistakeArray(6, 0, true), 1, n -> new int[] {n, n});
  }
}
