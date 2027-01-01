package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;

/**
 * A307854 Numbers k such that phi(r) + phi(s) = k has no solution, where phi is Euler totient function.
 * @author Gregory Morse
 */
public class A307854 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307854() {
    super(1, 1, new A307853(), 0);
  }
}
