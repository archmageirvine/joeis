package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346974 Expansion of e.g.f. log( 1 + (exp(x) - 1)^2 / 2 ).
 * @author Georg Fischer
 */
public class A346974 extends EgfSequence {

  /** Construct the sequence. */
  public A346974() {
    super(2, "log(1+(exp(x)-1)^2/2)");
  }
}
