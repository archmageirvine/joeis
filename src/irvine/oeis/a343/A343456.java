package irvine.oeis.a343;

import irvine.oeis.FilterPositionSequence;

/**
 * A343456 Indices k for which A343376(k+1) = A343376(k)/k.
 * @author Gregory Morse
 */
public class A343456 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A343456() {
    super(1, 0, new A343376(), (n, t) -> n > 0 && t.mod(n) == 0);
  }
}
