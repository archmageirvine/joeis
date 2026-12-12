package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199828
 * @author Gregory Morse
 */
public class A199828 extends ArraySelector {

  /** Construct the sequence. */
  public A199828() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 4});
  }
}
