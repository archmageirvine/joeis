package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200176 Number of -3..3 arrays x(0..n-1) of n elements with zero sum and no two consecutive declines, no adjacent equal elements, and no element more than one greater than the previous (random base sawtooth pattern).
 * @author Gregory Morse
 */
public class A200176 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200176() {
    super(3, Rule.SAWTOOTH);
  }
}
