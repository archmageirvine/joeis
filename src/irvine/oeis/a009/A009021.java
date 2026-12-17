package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009021 Expansion of e.g.f. cos(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009021 extends EgfSequence {

  /** Construct the sequence. */
  public A009021() {
    super(0, "cos(log(1+tan(x)))");
  }
}
