package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009666 Expansion of tan(sin(x))*sinh(x).
 * @author Sean A. Irvine
 */
public class A009666 extends EgfSequence {

  /** Construct the sequence. */
  public A009666() {
    super(0, 2, "tan(sin(x))*sinh(x)");
  }
}
