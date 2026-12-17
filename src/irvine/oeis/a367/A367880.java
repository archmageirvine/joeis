package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367880 Expansion of e.g.f. 1/(1 - 2 * x * (exp(x) - 1)).
 * @author Georg Fischer
 */
public class A367880 extends EgfSequence {

  /** Construct the sequence. */
  public A367880() {
    super(0, "1/(1-((2*x)*(exp(x)-1)))");
  }
}
