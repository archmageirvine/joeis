package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009552 Expansion of e.g.f. sin(x)/cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009552 extends EgfSequence {

  /** Construct the sequence. */
  public A009552() {
    super(0, "sin(x)/cos(log(1+x))");
  }
}
