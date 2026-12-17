package irvine.oeis.a320;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A320418 O.g.f. A(x) satisfies: [x^n] exp(-n^3*A(x)) / (1 - n^3*x) = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A320418 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A320418() {
    super(n -> n.pow(3), (n, k) -> n.pow(3 * k));
  }
}
