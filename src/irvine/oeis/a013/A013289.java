package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013289 Expansion of e.g.f. tanh(log(x+1) - tanh(x)).
 * @author Sean A. Irvine
 */
public class A013289 extends EgfSequence {

  /** Construct the sequence. */
  public A013289() {
    super(0, "tanh((log(1+x)-tanh(x)))");
  }
}
