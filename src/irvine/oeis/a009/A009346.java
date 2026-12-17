package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009346 Expansion of log(1+sinh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009346 extends EgfSequence {

  /** Construct the sequence. */
  public A009346() {
    super(0, "log(1+sinh(sin(x)))");
  }
}
