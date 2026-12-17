package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009309 Expansion of log(1+log(1+sinh(x))).
 * @author Sean A. Irvine
 */
public class A009309 extends EgfSequence {

  /** Construct the sequence. */
  public A009309() {
    super(0, "log(1+log(1+sinh(x)))");
  }
}
