package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346944 Expansion of e.g.f. log( 1 + log(1 + x)^2 / 2 ).
 * @author Georg Fischer
 */
public class A346944 extends EgfSequence {

  /** Construct the sequence. */
  public A346944() {
    super(2, "log(1+log(1+x)^2/2)");
  }
}
