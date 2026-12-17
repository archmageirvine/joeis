package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009347 Expansion of log(1+sinh(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009347 extends EgfSequence {

  /** Construct the sequence. */
  public A009347() {
    super(0, "log(1+sinh(sinh(x)))");
  }
}
