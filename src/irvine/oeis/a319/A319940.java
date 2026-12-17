package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319940 O.g.f. A(x) satisfies [x^n] exp( -n*A(x) ) / (1 - n*x)^n = 0, for n &gt; 0.
 * @author Gregory Morse
 */
public class A319940 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319940() {
    super(n -> n, (n, k) -> n.pow(k + 1));
  }
}
