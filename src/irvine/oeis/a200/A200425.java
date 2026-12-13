package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200425
 * @author Gregory Morse
 */
public class A200425 extends ArraySelector {

  /** Construct the sequence. */
  public A200425() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 3});
  }
}
