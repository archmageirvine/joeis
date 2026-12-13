package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200178 Number of -5..5 arrays x(0..n-1) of n elements with zero sum and no two consecutive declines, no adjacent equal elements, and no element more than one greater than the previous (random base sawtooth pattern).
 * @author Gregory Morse
 */
public class A200178 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200178() {
    super(5, Rule.SAWTOOTH);
  }
}
