package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368232 Expansion of e.g.f. 1/(1 - x - log(1 + x)).
 * @author Georg Fischer
 */
public class A368232 extends EgfSequence {

  /** Construct the sequence. */
  public A368232() {
    super(0, "1/((1-x)-log((1+x)))");
  }
}
