package irvine.oeis.a253;

import irvine.oeis.SignedWindowSum;

/**
 * A253128 Number of length n+2 0..7 arrays with the sum of medians of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A253128 extends SignedWindowSum {

  /** Construct the sequence. */
  public A253128() {
    super(7, Score.MEDIAN);
  }
}
