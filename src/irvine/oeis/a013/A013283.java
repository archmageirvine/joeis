package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013283 Expansion of e.g.f. arcsin(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013283 extends EgfSequence {

  /** Construct the sequence. */
  public A013283() {
    super(0, "asin((log(1+x)-tanh(x)))");
  }
}
