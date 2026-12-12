package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199830
 * @author Gregory Morse
 */
public class A199830 extends ArraySelector {

  /** Construct the sequence. */
  public A199830() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 6});
  }
}
