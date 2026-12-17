package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367922 Expansion of e.g.f. 1/(1 - x + 2*log(1 - x)).
 * @author Georg Fischer
 */
public class A367922 extends EgfSequence {

  /** Construct the sequence. */
  public A367922() {
    super(0, "1/((1-x)+((2*x^0)*log((1-x))))");
  }
}
