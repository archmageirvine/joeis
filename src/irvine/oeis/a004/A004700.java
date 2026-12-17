package irvine.oeis.a004;

import irvine.oeis.gf.EgfSequence;

/**
 * A004700 Expansion of e.g.f. 1/(3 - exp(x) - exp(2*x)).
 * @author Sean A. Irvine
 */
public class A004700 extends EgfSequence {

  /** Construct the sequence. */
  public A004700() {
    super(0, "1/(3-exp(x)-exp(2*x))");
  }
}
