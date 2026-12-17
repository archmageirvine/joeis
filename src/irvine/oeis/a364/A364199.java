package irvine.oeis.a364;

import irvine.oeis.gf.EgfSequence;

/**
 * A364199 Expansion of e.g.f. 2*x/(exp(-2*x)+exp(x)).
 * @author Georg Fischer
 */
public class A364199 extends EgfSequence {

  /** Construct the sequence. */
  public A364199() {
    super(0, "(2*x)/(exp((0-(2*x)))+exp(x))");
  }
}
