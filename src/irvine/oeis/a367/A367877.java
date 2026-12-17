package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367877 Expansion of e.g.f. exp(x * (3 - 2*exp(x))).
 * @author Georg Fischer
 */
public class A367877 extends EgfSequence {

  /** Construct the sequence. */
  public A367877() {
    super(0, "exp((x*((3*x^0)-((2*x^0)*exp(x)))))");
  }
}
