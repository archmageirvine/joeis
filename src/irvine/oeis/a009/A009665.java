package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009665 E.g.f. tan(sin(x))*sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009665 extends EgfSequence {

  /** Construct the sequence. */
  public A009665() {
    super(0, 2, "tan(sin(x))*sin(x)");
  }
}
