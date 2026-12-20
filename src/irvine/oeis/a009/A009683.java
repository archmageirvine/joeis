package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009683 Expansion of tan(sinh(x))*x.
 * @author Sean A. Irvine
 */
public class A009683 extends EgfSequence {

  /** Construct the sequence. */
  public A009683() {
    super(0, 2, "tan(sinh(x))*x");
  }
}
