package irvine.oeis.a276;

import irvine.oeis.gf.EgfSequence;

/**
 * A276506 E.g.f.: exp(9*(exp(x)-1)).
 * @author Georg Fischer
 */
public class A276506 extends EgfSequence {

  /** Construct the sequence. */
  public A276506() {
    super(0, "exp(9*(exp(x)-1))");
  }
}
