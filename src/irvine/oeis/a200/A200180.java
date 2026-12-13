package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200180 Number of -7..7 arrays x(0..n-1) of n elements with zero sum and no two consecutive declines, no adjacent equal elements, and no element more than one greater than the previous (random base sawtooth pattern).
 * @author Gregory Morse
 */
public class A200180 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200180() {
    super(7, Rule.SAWTOOTH);
  }
}
