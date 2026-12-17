package irvine.oeis.a122;

import irvine.oeis.gf.EgfSequence;

/**
 * A122704 a(n) = Sum_{k=0..n} 3^(n-k)*A123125(n, k).
 *
 * E.g.f.: 2/(3-exp(2*x))
 * @author Georg Fischer
 */
public class A122704 extends EgfSequence {

  /** Construct the sequence. */
  public A122704() {
    super(0, "2/(3-exp((2*x)))");
  }
}
