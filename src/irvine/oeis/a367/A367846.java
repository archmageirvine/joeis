package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367846 Expansion of e.g.f. 1/(1 - x + log(1 - 3*x)).
 * @author Georg Fischer
 */
public class A367846 extends EgfSequence {

  /** Construct the sequence. */
  public A367846() {
    super(0, "1/((1-x)+log((1-(3*x))))");
  }
}
