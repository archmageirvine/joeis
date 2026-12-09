package irvine.oeis.a380;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A380174 a(n) is the least integer (in absolute value) not among the n initial terms of A377091; in case of a tie, preference is given to the positive value.
 * preference is given to the positive value.
 * @author Gregory Morse
 */
public class A380174 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A380174() {
    super(0, Measure.LEAST_MISSING);
  }
}
