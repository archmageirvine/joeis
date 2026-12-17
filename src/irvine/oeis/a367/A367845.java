package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367845 Expansion of e.g.f. 1/(1 - x + log(1 - 2*x)).
 * @author Georg Fischer
 */
public class A367845 extends EgfSequence {

  /** Construct the sequence. */
  public A367845() {
    super(0, "1/((1-x)+log((1-(2*x))))");
  }
}
