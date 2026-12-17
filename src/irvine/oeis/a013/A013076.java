package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013076 Expansion of e.g.f. tanh(arcsinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013076 extends EgfSequence {

  /** Construct the sequence. */
  public A013076() {
    super(0, "tanh((asinh(x)+log(1+x)))");
  }
}
