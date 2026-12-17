package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013253 Expansion of e.g.f. tanh(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013253 extends EgfSequence {

  /** Construct the sequence. */
  public A013253() {
    super(0, "tanh((log(1+x)-atan(x)))");
  }
}
