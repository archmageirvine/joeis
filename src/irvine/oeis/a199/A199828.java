package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199828 Number of -4..4 arrays x(0..n+1) of n+2 elements with zero sum and no two neighbors summing to zero.
 * @author Gregory Morse
 */
public class A199828 extends ArraySelector {

  /** Construct the sequence. */
  public A199828() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 4});
  }
}
