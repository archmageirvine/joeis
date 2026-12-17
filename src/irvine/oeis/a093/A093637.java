package irvine.oeis.a093;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A093637 G.f.: A(x) = Product_{n&gt;=0} 1/(1 - a(n)*x^(n+1)) = Sum_{n&gt;=0} a(n)*x^n.
 * @author Sean A. Irvine
 */
public class A093637 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A093637() {
    super(0, 0, 1, 1);
  }
}
