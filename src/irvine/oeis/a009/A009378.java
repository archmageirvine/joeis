package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009378 Expansion of log(1+tan(x)*sinh(x)).
 * @author Sean A. Irvine
 */
public class A009378 extends EgfSequence {

  /** Construct the sequence. */
  public A009378() {
    super(0, 2, "log(1+tan(x)*sinh(x))");
  }
}
