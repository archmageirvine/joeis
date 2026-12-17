package irvine.oeis.a253;

import irvine.oeis.SignedWindowSum;

/**
 * A253126 Number of length n+2 0..5 arrays with the sum of medians of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A253126 extends SignedWindowSum {

  /** Construct the sequence. */
  public A253126() {
    super(5, Score.MEDIAN);
  }
}
