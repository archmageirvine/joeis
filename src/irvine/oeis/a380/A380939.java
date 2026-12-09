package irvine.oeis.a380;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A380939 a(n) is the number of positive integers v that belong alongside their opposites -v to the minimal set of integers to add to the set {A377091(k), k = 0..A380938(n)} in order to obtain an integer interval.
 * integers to add to the set {A377091(k), k = 0..A380938(n)} in order to obtain an integer interval.
 * @author Gregory Morse
 */
public class A380939 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A380939() {
    super(1, Measure.PAIR_COUNT);
  }
}
