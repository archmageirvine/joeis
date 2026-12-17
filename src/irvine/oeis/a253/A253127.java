package irvine.oeis.a253;

import irvine.oeis.SignedWindowSum;

/**
 * A253127 Number of length n+2 0..6 arrays with the sum of medians of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A253127 extends SignedWindowSum {

  /** Construct the sequence. */
  public A253127() {
    super(6, Score.MEDIAN);
  }
}
