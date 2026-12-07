package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263891 Number of permutations of [n] containing exactly seven occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263891 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263891() {
    super(15, 7, new int[] {1, 3, 2});
  }
}
