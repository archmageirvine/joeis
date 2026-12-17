package irvine.oeis.a093;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A093635 G.f.: A(x) = Product_{n&gt;=0} (1+a(n)*x^(n+1))^2 = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A093635 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A093635() {
    super(0, 2, 0, 1);
  }
}
