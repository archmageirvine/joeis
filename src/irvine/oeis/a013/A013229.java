package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013229 Expansion of e.g.f. tanh(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013229 extends EgfSequence {

  /** Construct the sequence. */
  public A013229() {
    super(0, "tanh((log(1+x)-asin(x)))");
  }
}
