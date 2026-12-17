package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367923 Expansion of e.g.f. 1/(1 - x + 3*log(1 - x)).
 * @author Georg Fischer
 */
public class A367923 extends EgfSequence {

  /** Construct the sequence. */
  public A367923() {
    super(0, "1/((1-x)+((3*x^0)*log((1-x))))");
  }
}
