package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003703 Expansion of e.g.f. cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A003703 extends EgfSequence {

  /** Construct the sequence. */
  public A003703() {
    super(0, "cos(log(1+x))");
  }
}
