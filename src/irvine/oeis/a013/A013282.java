package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013282 Expansion of e.g.f.: sin(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013282 extends EgfSequence {

  /** Construct the sequence. */
  public A013282() {
    super(0, "sin((log(1+x)-tanh(x)))");
  }
}
