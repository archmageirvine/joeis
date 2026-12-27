package irvine.oeis.a073;

import irvine.oeis.a037.A037171;

/**
 * A073457 Numbers k such that phi(k) = pi(k) + 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073457 extends A037171 {

  /** Construct the sequence. */
  public A073457() {
    super(1, d -> d == 2);
  }
}
