package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375175 Expansion of e.g.f. exp( (exp( (exp(4*x) - 1)/2 ) - 1)/2 ).
 * @author Georg Fischer
 */
public class A375175 extends EgfSequence {

  /** Construct the sequence. */
  public A375175() {
    super(0, "exp(((exp(((exp((4*x))-1)/(2*x^0)))-1)/(2*x^0)))");
  }
}
