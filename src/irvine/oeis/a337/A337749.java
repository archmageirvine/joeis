package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337749 a(n) = n! * Sum_{k=0..floor(n/2)} (-1)^k / (n-2*k)!.
 * @author Georg Fischer
 */
public class A337749 extends EgfSequence {

  /** Construct the sequence. */
  public A337749() {
    super(0, "exp(x)/(1+x^2)");
  }
}
