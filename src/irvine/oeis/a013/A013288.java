package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013288 Expansion of e.g.f. arcsinh(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013288 extends EgfSequence {

  /** Construct the sequence. */
  public A013288() {
    super(0, "asinh((log(1+x)-tanh(x)))");
  }
}
