package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375950 Expansion of e.g.f. 1 / (5 - 4 * exp(x))^(3/2).
 * @author Georg Fischer
 */
public class A375950 extends EgfSequence {

  /** Construct the sequence. */
  public A375950() {
    super(0, "exp(-3*log(5-4*exp(x))/2)");
  }
}
