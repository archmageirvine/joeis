package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319938 O.g.f. A(x) satisfies [x^n] exp(-n*A(x)) / (1 - n*x) = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A319938 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319938() {
    super(n -> n, (n, k) -> n.pow(k));
  }
}
