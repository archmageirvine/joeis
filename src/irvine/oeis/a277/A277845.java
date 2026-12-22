package irvine.oeis.a277;

import irvine.oeis.base.DigitDifferenceSequence;

/**
 * A277845 The digits of the absolute difference |a(n+1)-a(n)| are a subsequence of the digits of a(n): Lexicographically first infinite sequence with this property and without negative or repeated terms.
 * @author Gregory Morse
 */
public class A277845 extends DigitDifferenceSequence {

  /** Construct the sequence. */
  public A277845() {
    super(Mode.SUBSEQUENCE);
  }
}
