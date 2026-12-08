package irvine.oeis.a328;

import irvine.oeis.ConsecutiveInversionSequence;

/**
 * A328507 Number of inversion sequences of length n avoiding the consecutive pattern 101.
 * @author Gregory Morse
 */
public class A328507 extends ConsecutiveInversionSequence {

  /** Construct the sequence. */
  public A328507() {
    super(Pattern.P101);
  }
}
