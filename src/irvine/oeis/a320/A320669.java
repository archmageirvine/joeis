package irvine.oeis.a320;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A320669 O.g.f. A(x) satisfies: [x^n] exp(-n^3*A(x)) / (1 - n^2*x)^n = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A320669 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A320669() {
    super(n -> n.pow(3), (n, k) -> n.pow(2 * k + 1));
  }
}
