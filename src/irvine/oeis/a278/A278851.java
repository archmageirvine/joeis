package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278851
 * @author Gregory Morse
 */
public class A278851 extends ArraySelector {

  /** Construct the sequence. */
  public A278851() {
    super(1, new LexicographicMistakeArray(2, 3, true), 1, n -> new int[] {n, 4});
  }
}
