package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013197 Expansion of e.g.f. log(sec(x) + sinh(x)).
 * @author Sean A. Irvine
 */
public class A013197 extends EgfSequence {

  /** Construct the sequence. */
  public A013197() {
    super(0, "log((sec(x)+sinh(x)))");
  }
}
