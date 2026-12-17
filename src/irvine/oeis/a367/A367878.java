package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367878 Expansion of e.g.f. 1/(1 + 2 * x * log(1-x)).
 * @author Georg Fischer
 */
public class A367878 extends EgfSequence {

  /** Construct the sequence. */
  public A367878() {
    super(0, "1/(1+((2*x)*log((1-x))))");
  }
}
