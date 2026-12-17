package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009077 Expansion of e.g.f. cos(tan(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009077 extends EgfSequence {

  /** Construct the sequence. */
  public A009077() {
    super(0, "cos((tan(x)*log(1+x)))");
  }
}
