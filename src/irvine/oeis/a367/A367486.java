package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367486 Expansion of e.g.f. 1/(3 - 2*exp(x))^x.
 * @author Georg Fischer
 */
public class A367486 extends EgfSequence {

  /** Construct the sequence. */
  public A367486() {
    super(0, "1/exp((log(((3*x^0)-((2*x^0)*exp(x))))*x))");
  }
}
