package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009362 Expansion of log(1 + sinh(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009362 extends EgfSequence {

  /** Construct the sequence. */
  public A009362() {
    super(0, "log(1 + sinh(x)/exp(x))");
  }
}
