package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013265 Expansion of e.g.f. tanh(log(x+1) - sinh(x)).
 * @author Sean A. Irvine
 */
public class A013265 extends EgfSequence {

  /** Construct the sequence. */
  public A013265() {
    super(0, "tanh((log(1+x)-sinh(x)))");
  }
}
