package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009037 Expansion of E.g.f. cos(sin(sin(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009037 extends EgfSequence {

  /** Construct the sequence. */
  public A009037() {
    super(0, 2, "cos(sin(sin(x)))");
  }
}
