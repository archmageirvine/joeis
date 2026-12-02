package irvine.oeis.a113;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A113228 a(n) is the number of permutations of [1..n] that avoid the consecutive pattern 1324 (equally, the permutations that avoid 4231).
 * @author Gregory Morse
 */
public class A113228 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A113228() {
    super(0, 0, new int[] {1, 3, 2, 4});
  }
}
