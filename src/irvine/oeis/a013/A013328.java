package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013328 Expansion of e.g.f. sin(exp(x)-sec(x)).
 * @author Sean A. Irvine
 */
public class A013328 extends EgfSequence {

  /** Construct the sequence. */
  public A013328() {
    super(0, "sin((exp(x)-sec(x)))");
  }
}
