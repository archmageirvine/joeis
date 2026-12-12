package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200428
 * @author Gregory Morse
 */
public class A200428 extends ArraySelector {

  /** Construct the sequence. */
  public A200428() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 6});
  }
}
