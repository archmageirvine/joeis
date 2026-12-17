package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337751 a(n) = n! * Sum_{k=0..floor(n/4)} (-1)^k / (n-4*k)!.
 *
 * E.g.f.: exp(x)/(1+x^4)
 * @author Georg Fischer
 */
public class A337751 extends EgfSequence {

  /** Construct the sequence. */
  public A337751() {
    super(0, "exp(x)/(1+x^4)");
  }
}
