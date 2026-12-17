package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346987 Expansion of e.g.f. 1 / (1 + 5 * log(1 - x))^(1/5).
 * @author Georg Fischer
 */
public class A346987 extends EgfSequence {

  /** Construct the sequence. */
  public A346987() {
    super(0, "exp(-log(1+5*log(1-x))/5)");
  }
}
