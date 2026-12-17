package irvine.oeis.a364;

import irvine.oeis.gf.EgfSequence;

/**
 * A364112 Expansion of e.g.f. 3*x/(exp(-3*x)+exp(-x)+exp(x)).
 * @author Georg Fischer
 */
public class A364112 extends EgfSequence {

  /** Construct the sequence. */
  public A364112() {
    super(0, "(3*x)/((exp((0-(3*x)))+exp((0-x)))+exp(x))");
  }
}
