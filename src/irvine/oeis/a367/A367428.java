package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367428 Expansion of e.g.f. 1 / (1 - log(1 + 3*x))^(2/3).
 * @author Georg Fischer
 */
public class A367428 extends EgfSequence {

  /** Construct the sequence. */
  public A367428() {
    super(0, "1/exp((log((1-log((1+(3*x)))))*((2*x^0)/(3*x^0))))");
  }
}
