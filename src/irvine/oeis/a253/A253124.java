package irvine.oeis.a253;

import irvine.oeis.SignedWindowSum;

/**
 * A253124 Number of length n+2 0..3 arrays with the sum of medians of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A253124 extends SignedWindowSum {

  /** Construct the sequence. */
  public A253124() {
    super(3, Score.MEDIAN);
  }
}
