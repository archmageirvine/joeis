package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013202 Expansion of e.g.f. log(sech(x) + sin(x)).
 * @author Sean A. Irvine
 */
public class A013202 extends EgfSequence {

  /** Construct the sequence. */
  public A013202() {
    super(0, "log((sech(x)+sin(x)))");
  }
}
