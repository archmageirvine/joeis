package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200174 Number of -1..1 arrays x(0..n-1) of n elements with zero sum and no two consecutive declines, no adjacent equal elements, and no element more than one greater than the previous (random base sawtooth pattern).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200174 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200174() {
    super(1, Rule.SAWTOOTH);
  }
}
