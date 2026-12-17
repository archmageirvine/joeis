package irvine.oeis.a203;

import irvine.oeis.gf.SelfWeightedProduct;

/**
 * A203508 G.f.: Product_{n&gt;=0} (1+a(n)*x^(n+1))^3 = Sum_{n&gt;=0} a(n)*x^n.
 * @author Gregory Morse
 */
public class A203508 extends SelfWeightedProduct {

  /** Construct the sequence. */
  public A203508() {
    super(0, 3, 0, 1);
  }
}
