package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229770
 * @author Gregory Morse
 */
public class A229770 extends ArraySelector {

  /** Construct the sequence. */
  public A229770() {
    super(1, new LexicographicMistakeArray(3, 0, true), 1, n -> new int[] {n, n});
  }
}
