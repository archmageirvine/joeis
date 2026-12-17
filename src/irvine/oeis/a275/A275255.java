package irvine.oeis.a275;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A275255 G.f.: A(x) = x*Product_{n&gt;=1} (1+a(n)^2*x^n) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A275255 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A275255() {
    super(1, 1, 0, 2);
  }
}
