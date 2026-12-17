package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013120 Expansion of e.g.f. tan(tanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013120 extends EgfSequence {

  /** Construct the sequence. */
  public A013120() {
    super(0, "tan((tanh(x)+log(1+x)))");
  }
}
