package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009341 Expansion of e.g.f. log(1 + sin(x)*x), even powers only.
 * @author Sean A. Irvine
 */
public class A009341 extends EgfSequence {

  /** Construct the sequence. */
  public A009341() {
    super(0, 2, "log(1 + sin(x)*x)");
  }
}
