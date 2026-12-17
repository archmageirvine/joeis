package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368233 Expansion of e.g.f. 1/(1 - 2*x - log(1 + x)).
 * @author Georg Fischer
 */
public class A368233 extends EgfSequence {

  /** Construct the sequence. */
  public A368233() {
    super(0, "1/((1-(2*x))-log((1+x)))");
  }
}
