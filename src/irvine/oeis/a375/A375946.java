package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375946 Expansion of e.g.f. 1 / (1 + 3 * log(1 - x))^(4/3).
 * @author Georg Fischer
 */
public class A375946 extends EgfSequence {

  /** Construct the sequence. */
  public A375946() {
    super(0, "1/exp((log((1+((3*x^0)*log((1-x)))))*((4*x^0)/(3*x^0))))");
  }
}
