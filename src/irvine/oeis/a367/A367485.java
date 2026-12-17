package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367485 Expansion of e.g.f. 1/(3 - 2*exp(x))^(x/2).
 * @author Georg Fischer
 */
public class A367485 extends EgfSequence {

  /** Construct the sequence. */
  public A367485() {
    super(0, "1/exp((log(((3*x^0)-((2*x^0)*exp(x))))*(x/(2*x^0))))");
  }
}
