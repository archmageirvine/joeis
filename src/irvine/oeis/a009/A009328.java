package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009328 Expansion of log(1+sin(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009328 extends EgfSequence {

  /** Construct the sequence. */
  public A009328() {
    super(0, "log(1+sin(sinh(x)))");
  }
}
