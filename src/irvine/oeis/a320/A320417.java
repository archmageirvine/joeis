package irvine.oeis.a320;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A320417 O.g.f. A(x) satisfies: [x^n] exp(-n^2*A(x)) / (1 - n^2*x) = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A320417 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A320417() {
    super(n -> n.square(), (n, k) -> n.pow(2 * k));
  }
}
