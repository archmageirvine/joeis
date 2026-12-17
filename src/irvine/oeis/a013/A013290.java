package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013290 Expansion of e.g.f. arctanh(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013290 extends EgfSequence {

  /** Construct the sequence. */
  public A013290() {
    super(0, "atanh((log(1+x)-tanh(x)))");
  }
}
