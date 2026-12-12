package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200424
 * @author Gregory Morse
 */
public class A200424 extends ArraySelector {

  /** Construct the sequence. */
  public A200424() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 2});
  }
}
