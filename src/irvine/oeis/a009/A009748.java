package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009748 Expansion of e.g.f. tan(x)*tan(sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009748 extends EgfSequence {

  /** Construct the sequence. */
  public A009748() {
    super(0, 2, "tan(x)*tan(sin(x))");
  }
}
