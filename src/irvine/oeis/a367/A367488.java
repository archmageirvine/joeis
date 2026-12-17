package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367488 Expansion of e.g.f. 1/(4 - 3*exp(x))^x.
 * @author Georg Fischer
 */
public class A367488 extends EgfSequence {

  /** Construct the sequence. */
  public A367488() {
    super(0, "1/exp((log(((4*x^0)-((3*x^0)*exp(x))))*x))");
  }
}
