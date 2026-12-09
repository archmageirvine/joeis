package irvine.oeis.a378;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A378385 a(n) is the length of the largest finite maximal run of consecutive integers missing from the set {A377091(k), k = 0..n}, or 0 if no such run exists.
 * {A377091(k), k = 0..n}, or 0 if no such run exists.
 * @author Gregory Morse
 */
public class A378385 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A378385() {
    super(0, Measure.LARGEST_GAP);
  }
}
