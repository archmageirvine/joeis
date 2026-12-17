package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013009 Expansion of e.g.f. log(cos(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013009 extends EgfSequence {

  /** Construct the sequence. */
  public A013009() {
    super(0, "log((cos(x)+log(1+x)))");
  }
}
