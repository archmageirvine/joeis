package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013208 Expansion of e.g.f. log(sech(x) + tanh(x)).
 * @author Sean A. Irvine
 */
public class A013208 extends EgfSequence {

  /** Construct the sequence. */
  public A013208() {
    super(0, "log((sech(x)+tanh(x)))");
  }
}
