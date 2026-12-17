package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003728 Expansion of e.g.f. log(1+x*cos(x)).
 * @author Sean A. Irvine
 */
public class A003728 extends EgfSequence {

  /** Construct the sequence. */
  public A003728() {
    super(0, "log(1+x*cos(x))");
  }
}
