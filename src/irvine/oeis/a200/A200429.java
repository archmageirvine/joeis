package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200429
 * @author Gregory Morse
 */
public class A200429 extends ArraySelector {

  /** Construct the sequence. */
  public A200429() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 7});
  }
}
