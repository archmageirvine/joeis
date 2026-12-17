package irvine.oeis.a364;

import irvine.oeis.gf.EgfSequence;

/**
 * A364069 Dowling numbers: e.g.f. exp(x + (exp(b*x)-1)/b) with b = 63.
 * @author Georg Fischer
 */
public class A364069 extends EgfSequence {

  /** Construct the sequence. */
  public A364069() {
    super(0, "exp((x+((exp(((63)*x))-1)/((63)*x^0))))");
  }
}
