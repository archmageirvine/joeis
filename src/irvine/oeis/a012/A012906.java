package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012906 Expansion of e.g.f. tanh(arcsin(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012906 extends EgfSequence {

  /** Construct the sequence. */
  public A012906() {
    super(0, "tanh((asin(x)+log(1+x)))");
  }
}
