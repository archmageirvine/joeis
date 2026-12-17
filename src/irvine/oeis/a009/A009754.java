package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009754 Expansion of e.g.f. tan(x)/cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009754 extends EgfSequence {

  /** Construct the sequence. */
  public A009754() {
    super(0, "tan(x)/cos(log(1+x))");
  }
}
