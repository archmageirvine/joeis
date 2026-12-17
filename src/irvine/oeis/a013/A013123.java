package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013123 Expansion of e.g.f. sinh(tanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013123 extends EgfSequence {

  /** Construct the sequence. */
  public A013123() {
    super(0, "sinh((tanh(x)+log(1+x)))");
  }
}
