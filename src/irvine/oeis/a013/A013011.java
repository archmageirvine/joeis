package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013011 Expansion of e.g.f. log(cos(x) + tan(x)).
 * @author Sean A. Irvine
 */
public class A013011 extends EgfSequence {

  /** Construct the sequence. */
  public A013011() {
    super(0, "log((cos(x)+tan(x)))");
  }
}
