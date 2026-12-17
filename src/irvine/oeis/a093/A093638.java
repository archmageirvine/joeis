package irvine.oeis.a093;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A093638 G.f. satisfies: A(x) = Product_{n&gt;=0} 1/(1-a(n)*x^(n+1))^2 = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A093638 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A093638() {
    super(0, 0, 2, 1);
  }
}
