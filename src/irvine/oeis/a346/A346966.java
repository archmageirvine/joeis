package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346966 Expansion of e.g.f. -log( 1 - log(1 - x)^2 / 2 ).
 * @author Georg Fischer
 */
public class A346966 extends EgfSequence {

  /** Construct the sequence. */
  public A346966() {
    super(2, "-log(1-log(1-x)^2/2)");
  }
}
