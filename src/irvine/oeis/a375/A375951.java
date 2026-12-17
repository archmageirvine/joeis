package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375951 Expansion of e.g.f. 1 / (1 + 3 * log(1 - x))^(5/3).
 * @author Georg Fischer
 */
public class A375951 extends EgfSequence {

  /** Construct the sequence. */
  public A375951() {
    super(0, "exp(-5*log(1+3*log(1-x))/3)");
  }
}
