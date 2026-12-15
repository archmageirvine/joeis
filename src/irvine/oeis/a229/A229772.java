package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229772
 * @author Gregory Morse
 */
public class A229772 extends ArraySelector {

  /** Construct the sequence. */
  public A229772() {
    super(1, new LexicographicMistakeArray(5, 0, true), 1, n -> new int[] {n, n});
  }
}
