package irvine.oeis.a078;

import irvine.oeis.gf.EgfSequence;

/**
 * A078468 Distinct compositions of the complete graph on n+2 vertices with one edge removed (K^-_{n+2}).
 *
 * E.g.f.: (-1+exp(x)+exp(2*x))*exp(exp(x)-1)
 * @author Georg Fischer
 */
public class A078468 extends EgfSequence {

  /** Construct the sequence. */
  public A078468() {
    super(0, "(((-1)+exp(x))+exp((2*x)))*exp((exp(x)-1))");
  }
}
