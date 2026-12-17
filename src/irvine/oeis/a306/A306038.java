package irvine.oeis.a306;

import irvine.oeis.gf.EgfSequence;

/**
 * A306038 Expansion of e.g.f. (1 + x)/(1 - log(1 + x)).
 *
 * E.g.f.: (1 + x)/(1 - log(1 + x))
 * @author Georg Fischer
 */
public class A306038 extends EgfSequence {

  /** Construct the sequence. */
  public A306038() {
    super(0, "(1+x)/(1-log((1+x)))");
  }
}
