package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009699 Expansion of tan(tan(x))*sinh(x).
 * @author Sean A. Irvine
 */
public class A009699 extends EgfSequence {

  /** Construct the sequence. */
  public A009699() {
    super(0, 2, "tan(tan(x))*sinh(x)");
  }
}
