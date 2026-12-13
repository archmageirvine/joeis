package irvine.oeis.a199;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199825 Number of -1..1 arrays x(0..n+1) of n+2 elements with zero sum and no two neighbors summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199825 extends ArraySelector {

  /** Construct the sequence. */
  public A199825() {
    super(1, new AdjacentSumWords(false), 1, n -> new int[] {n, 1});
  }
}
