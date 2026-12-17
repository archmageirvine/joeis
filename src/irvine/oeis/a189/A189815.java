package irvine.oeis.a189;

import irvine.oeis.gf.EgfSequence;

/**
 * A189815 Expansion of e.g.f. log(1/(1-arcsin(x))).
 *
 * E.g.f.: log(1/(1-arcsin(x)))
 * @author Georg Fischer
 */
public class A189815 extends EgfSequence {

  /** Construct the sequence. */
  public A189815() {
    super(1, "log((1/(1-asin(x))))");
  }
}
