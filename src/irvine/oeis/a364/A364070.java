package irvine.oeis.a364;

import irvine.oeis.gf.EgfSequence;

/**
 * A364070 Dowling numbers: e.g.f. exp(x + (exp(b*x)-1)/b) with b=624.
 * @author Georg Fischer
 */
public class A364070 extends EgfSequence {

  /** Construct the sequence. */
  public A364070() {
    super(0, "exp((x+((exp(((624)*x))-1)/((624)*x^0))))");
  }
}
