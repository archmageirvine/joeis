package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009345 Expansion of log(1+sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009345 extends EgfSequence {

  /** Construct the sequence. */
  public A009345() {
    super(0, "log(1+sinh(log(1+x)))");
  }
}
