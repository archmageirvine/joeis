package irvine.oeis.a380;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A380501 Least positive integer v that belongs alongside its opposite -v to the minimal set of integers to add to the set {A377091(k), k = 0..A380938(n)} in order to obtain an integer interval.
 * the set {A377091(k), k = 0..A380938(n)} in order to obtain an integer interval.
 * @author Gregory Morse
 */
public class A380501 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A380501() {
    super(1, Measure.LEAST_PAIR);
  }
}
