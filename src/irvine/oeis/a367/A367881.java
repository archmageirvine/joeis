package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367881 Expansion of e.g.f. 1/(1 - 3 * x * (exp(x) - 1)).
 * @author Georg Fischer
 */
public class A367881 extends EgfSequence {

  /** Construct the sequence. */
  public A367881() {
    super(0, "1/(1-((3*x)*(exp(x)-1)))");
  }
}
