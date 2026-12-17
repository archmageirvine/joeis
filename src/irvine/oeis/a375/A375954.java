package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375954 Expansion of e.g.f. 1 / (3 - 2 * exp(x))^(5/2).
 * @author Georg Fischer
 */
public class A375954 extends EgfSequence {

  /** Construct the sequence. */
  public A375954() {
    super(0, "exp(-5*log(3-2*exp(x))/2)");
  }
}
