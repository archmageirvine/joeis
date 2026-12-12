package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199829
 * @author Gregory Morse
 */
public class A199829 extends ArraySelector {

  /** Construct the sequence. */
  public A199829() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 5});
  }
}
