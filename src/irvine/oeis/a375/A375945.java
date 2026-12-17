package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375945 Expansion of e.g.f. 1 / (1 + 2 * log(1 - x))^(3/2).
 * @author Georg Fischer
 */
public class A375945 extends EgfSequence {

  /** Construct the sequence. */
  public A375945() {
    super(0, "1/exp((log((1+((2*x^0)*log((1-x)))))*((3*x^0)/(2*x^0))))");
  }
}
