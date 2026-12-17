package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009080 Expansion of e.g.f. cos(x*tan(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009080 extends EgfSequence {

  /** Construct the sequence. */
  public A009080() {
    super(0, 2, "cos((x*tan(x)))");
  }
}
