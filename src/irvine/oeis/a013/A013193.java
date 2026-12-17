package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013193 Expansion of e.g.f. log(sec(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013193 extends EgfSequence {

  /** Construct the sequence. */
  public A013193() {
    super(0, "log((sec(x)+log(1+x)))");
  }
}
