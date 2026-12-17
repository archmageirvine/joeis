package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375953 Expansion of e.g.f. 1 / (1 + 2 * log(1 - x))^(5/2).
 * @author Georg Fischer
 */
public class A375953 extends EgfSequence {

  /** Construct the sequence. */
  public A375953() {
    super(0, "exp(-5*log(1+2*log(1-x))/2)");
  }
}
