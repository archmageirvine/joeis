package irvine.oeis.a253;

import irvine.oeis.SignedWindowSum;

/**
 * A253125 Number of length n+2 0..4 arrays with the sum of medians of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A253125 extends SignedWindowSum {

  /** Construct the sequence. */
  public A253125() {
    super(4, Score.MEDIAN);
  }
}
