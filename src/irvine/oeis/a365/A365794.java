package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365794 Expansion of e.g.f. 1 / (3 - 2 * exp(2*x))^(3/4).
 * @author Georg Fischer
 */
public class A365794 extends EgfSequence {

  /** Construct the sequence. */
  public A365794() {
    super(0, "1/exp((log(((3*x^0)-((2*x^0)*exp((2*x)))))*((3*x^0)/(4*x^0))))");
  }
}
