package irvine.oeis.a328;

import irvine.oeis.ConsecutiveInversionSequence;

/**
 * A328504 Number of inversion sequences of length n avoiding the consecutive pattern 010.
 * @author Gregory Morse
 */
public class A328504 extends ConsecutiveInversionSequence {

  /** Construct the sequence. */
  public A328504() {
    super(Pattern.P010);
  }
}
