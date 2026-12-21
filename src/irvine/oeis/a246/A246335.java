package irvine.oeis.a246;

import irvine.oeis.FilterSequence;

/**
 * A246335 Second bisection of A246333.
 * @author Gregory Morse
 */
public class A246335 extends FilterSequence {

  /** Construct the sequence. */
  public A246335() {
    super(0, new A246333(), (k, v) -> (k & 1) == 1);
  }
}
