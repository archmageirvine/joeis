package irvine.oeis.a182;

import irvine.oeis.gf.EgfSequence;

/**
 * A182661 Expansion of x^3*exp(-x)/(3*(1-x)).
 * @author Georg Fischer
 */
public class A182661 extends EgfSequence {

  /** Construct the sequence. */
  public A182661() {
    super(3, "x^3*exp(-x)/(3*(1-x))");
  }
}
