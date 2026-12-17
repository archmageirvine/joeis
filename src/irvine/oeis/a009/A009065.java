package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009065 Expansion of e.g.f. cos(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009065 extends EgfSequence {

  /** Construct the sequence. */
  public A009065() {
    super(0, "cos(tan(log(1+x)))");
  }
}
