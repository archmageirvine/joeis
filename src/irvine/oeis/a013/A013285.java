package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013285 Expansion of e.g.f.: arctan(log(x+1)-tanh(x)).
 * @author Sean A. Irvine
 */
public class A013285 extends EgfSequence {

  /** Construct the sequence. */
  public A013285() {
    super(2, "atan((log(1+x)-tanh(x)))");
  }
}
