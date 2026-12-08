package irvine.oeis.a328;

import irvine.oeis.ConsecutiveInversionSequence;

/**
 * A328500 Number of inversion sequences of length n avoiding the consecutive pattern 102.
 * @author Gregory Morse
 */
public class A328500 extends ConsecutiveInversionSequence {

  /** Construct the sequence. */
  public A328500() {
    super(Pattern.P102);
  }
}
