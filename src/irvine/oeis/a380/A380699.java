package irvine.oeis.a380;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A380699 Numbers m such that the set {A377091(k), k = 0..m} is an integer interval.
 * @author Gregory Morse
 */
public class A380699 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A380699() {
    super(1, Measure.INTERVAL_INDEX);
  }
}
