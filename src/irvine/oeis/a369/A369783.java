package irvine.oeis.a369;

import irvine.oeis.gf.EgfSequence;

/**
 * A369783 Expansion of e.g.f. exp( exp(3*(exp(x)-1))-1 ).
 * @author Georg Fischer
 */
public class A369783 extends EgfSequence {

  /** Construct the sequence. */
  public A369783() {
    super(0, "exp((exp(((3*x^0)*(exp(x)-1)))-1))");
  }
}
