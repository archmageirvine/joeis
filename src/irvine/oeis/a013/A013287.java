package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013287 Expansion of e.g.f. sinh(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013287 extends EgfSequence {

  /** Construct the sequence. */
  public A013287() {
    super(0, "sinh((log(1+x)-tanh(x)))");
  }
}
