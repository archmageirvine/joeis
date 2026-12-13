package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199825
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199825 extends ArraySelector {

  /** Construct the sequence. */
  public A199825() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 1});
  }
}
