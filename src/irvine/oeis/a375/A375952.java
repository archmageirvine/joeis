package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375952 Expansion of e.g.f. 1 / (4 - 3 * exp(x))^(5/3).
 * @author Georg Fischer
 */
public class A375952 extends EgfSequence {

  /** Construct the sequence. */
  public A375952() {
    super(0, "exp(-5*log(4-3*exp(x))/3)");
  }
}
