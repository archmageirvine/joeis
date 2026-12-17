package irvine.oeis.a202;

import irvine.oeis.gf.EgfSequence;

/**
 * A202139 Expansion of e.g.f. log(1/(1-artanh(x))).
 *
 * E.g.f.: log(1/(1-arctanh(x)))
 * @author Georg Fischer
 */
public class A202139 extends EgfSequence {

  /** Construct the sequence. */
  public A202139() {
    super(0, "log((1/(1-atanh(x))))");
  }
}
