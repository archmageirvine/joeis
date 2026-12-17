package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013199 Expansion of e.g.f. log(sec(x) + tanh(x)).
 * @author Sean A. Irvine
 */
public class A013199 extends EgfSequence {

  /** Construct the sequence. */
  public A013199() {
    super(0, "log((sec(x)+tanh(x)))");
  }
}
