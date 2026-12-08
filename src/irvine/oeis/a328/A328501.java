package irvine.oeis.a328;

import irvine.oeis.ConsecutiveInversionSequence;

/**
 * A328501 Number of inversion sequences of length n avoiding the consecutive pattern 201.
 * @author Gregory Morse
 */
public class A328501 extends ConsecutiveInversionSequence {

  /** Construct the sequence. */
  public A328501() {
    super(Pattern.P201);
  }
}
