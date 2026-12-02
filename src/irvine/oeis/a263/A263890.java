package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263890 Number of permutations of [n] containing exactly six occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263890 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263890() {
    super(13, 6, new int[] {1, 3, 2});
  }
}
