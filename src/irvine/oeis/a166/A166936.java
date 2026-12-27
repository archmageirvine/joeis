package irvine.oeis.a166;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A166936 Positive integers n such that when they are written in binary, the longest palindromic substring (or at least one of which that is tied for longest) in binary n begins and ends with a 0.
 * @author Gregory Morse
 */
public class A166936 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A166936() {
    super(1, n -> DigitSetRows.longestBinaryZero(n));
  }
}
