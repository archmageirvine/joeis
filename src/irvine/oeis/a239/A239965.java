package irvine.oeis.a239;

import irvine.oeis.InverseSequence;
import irvine.oeis.a238.A238862;

/**
 * A239965 Where the n-th nonprime occurs in the nonprime EKG sequence A240024.
 * @author Gregory Morse
 */
public class A239965 extends InverseSequence {

  /** Construct the sequence. */
  public A239965() {
    super(1, new A238862());
  }
}
