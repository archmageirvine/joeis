package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009698 Expansion of tan(tan(x))*sin(x).
 * @author Sean A. Irvine
 */
public class A009698 extends EgfSequence {

  /** Construct the sequence. */
  public A009698() {
    super(0, 2, "tan(tan(x))*sin(x)");
  }
}
