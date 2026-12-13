package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200175 Number of -2..2 arrays x(0..n-1) of n elements with zero sum and no two consecutive declines, no adjacent equal elements, and no element more than one greater than the previous (random base sawtooth pattern).
 * @author Gregory Morse
 */
public class A200175 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200175() {
    super(2, Rule.SAWTOOTH);
  }
}
