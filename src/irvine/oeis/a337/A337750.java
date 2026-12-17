package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337750 a(n) = n! * Sum_{k=0..floor(n/3)} (-1)^k / (n-3*k)!.
 *
 * E.g.f.: exp(x)/(1+x^3)
 * @author Georg Fischer
 */
public class A337750 extends EgfSequence {

  /** Construct the sequence. */
  public A337750() {
    super(0, "exp(x)/(1+x^3)");
  }
}
