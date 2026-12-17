package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013167 Expansion of e.g.f. log(arctanh(x) + exp(x)).
 * @author Sean A. Irvine
 */
public class A013167 extends EgfSequence {

  /** Construct the sequence. */
  public A013167() {
    super(0, "log((atanh(x)+exp(x)))");
  }
}
