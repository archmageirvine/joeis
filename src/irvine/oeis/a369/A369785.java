package irvine.oeis.a369;

import irvine.oeis.gf.EgfSequence;

/**
 * A369785 Expansion of e.g.f. exp( (exp(3*(exp(x)-1))-1)/3 ).
 * @author Georg Fischer
 */
public class A369785 extends EgfSequence {

  /** Construct the sequence. */
  public A369785() {
    super(0, "exp(((exp(((3*x^0)*(exp(x)-1)))-1)/(3*x^0)))");
  }
}
