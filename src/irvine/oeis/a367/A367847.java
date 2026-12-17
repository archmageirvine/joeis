package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367847 Expansion of e.g.f. 1/(1 - x + log(1 - 4*x)).
 * @author Georg Fischer
 */
public class A367847 extends EgfSequence {

  /** Construct the sequence. */
  public A367847() {
    super(0, "1/((1-x)+log((1-(4*x))))");
  }
}
