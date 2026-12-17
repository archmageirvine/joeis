package irvine.oeis.a369;

import irvine.oeis.gf.EgfSequence;

/**
 * A369784 Expansion of e.g.f. exp( (exp(2*(exp(x)-1))-1)/2 ).
 * @author Georg Fischer
 */
public class A369784 extends EgfSequence {

  /** Construct the sequence. */
  public A369784() {
    super(0, "exp(((exp(((2*x^0)*(exp(x)-1)))-1)/(2*x^0)))");
  }
}
