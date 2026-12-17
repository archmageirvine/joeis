package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319939 O.g.f. A(x) satisfies: [x^n] exp(-n^2*A(x)) / (1 - n*x)^n = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A319939 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319939() {
    super(n -> n.square(), (n, k) -> n.pow(k + 1));
  }
}
