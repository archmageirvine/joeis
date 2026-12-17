package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013204 E.g.f. log(sech(x) + tan(x)).
 * @author Sean A. Irvine
 */
public class A013204 extends EgfSequence {

  /** Construct the sequence. */
  public A013204() {
    super(0, "log((sech(x)+tan(x)))");
  }
}
