package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009316 Expansion of log(1+log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009316 extends EgfSequence {

  /** Construct the sequence. */
  public A009316() {
    super(0, "log(1+log(1+x))/cos(x)");
  }
}
