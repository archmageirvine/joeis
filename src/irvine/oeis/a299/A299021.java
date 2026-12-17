package irvine.oeis.a299;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A299021 G.f.: A(x) = Sum_{n&gt;=1} a(n)*x^n = x*Product_{n&gt;=1} (1 + a(n)*x^n)/(1 - a(n)*x^n).
 * @author Gregory Morse
 */
public class A299021 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A299021() {
    super(1, 1, 1, 1);
  }
}
