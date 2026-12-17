package irvine.oeis.a276;

import irvine.oeis.gf.EgfSequence;

/**
 * A276507 E.g.f.: exp(10*(exp(x)-1)).
 * @author Georg Fischer
 */
public class A276507 extends EgfSequence {

  /** Construct the sequence. */
  public A276507() {
    super(0, "exp(10*(exp(x)-1))");
  }
}
