package irvine.oeis.a380;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A380938 Numbers m such that the minimal set of integers to add to the set {A377091(k), k = 0..m} in order to obtain an integer interval contains a positive integer v and its opposite -v.
 * obtain an integer interval contains a positive integer v and its opposite -v.
 * @author Gregory Morse
 */
public class A380938 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A380938() {
    super(1, Measure.PAIR_INDEX);
  }
}
