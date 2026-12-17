package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013194 Expansion of e.g.f. log(sec(x) + sin(x)).
 * @author Sean A. Irvine
 */
public class A013194 extends EgfSequence {

  /** Construct the sequence. */
  public A013194() {
    super(0, "log((sec(x)+sin(x)))");
  }
}
