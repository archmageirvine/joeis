package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009039 Expansion of E.g.f. cos(sin(tan(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009039 extends EgfSequence {

  /** Construct the sequence. */
  public A009039() {
    super(0, 2, "cos(sin(tan(x)))");
  }
}
