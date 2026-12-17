package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375949 Expansion of e.g.f. 1 / (4 - 3 * exp(x))^(4/3).
 * @author Georg Fischer
 */
public class A375949 extends EgfSequence {

  /** Construct the sequence. */
  public A375949() {
    super(0, "1/exp((log(((4*x^0)-((3*x^0)*exp(x))))*((4*x^0)/(3*x^0))))");
  }
}
