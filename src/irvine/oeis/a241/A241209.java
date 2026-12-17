package irvine.oeis.a241;

import irvine.oeis.gf.EgfSequence;

/**
 * A241209 a(n) = E(n) - E(n+1), where E(n) are the Euler numbers A122045(n).
 *
 * E.g.f.: exp(x)/cosh(x)^2
 * @author Georg Fischer
 */
public class A241209 extends EgfSequence {

  /** Construct the sequence. */
  public A241209() {
    super(0, "exp(x)/(cosh(x)^2)");
  }
}
