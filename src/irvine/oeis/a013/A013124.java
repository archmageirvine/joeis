package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013124 Expansion of e.g.f. arcsinh(tanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013124 extends EgfSequence {

  /** Construct the sequence. */
  public A013124() {
    super(0, "asinh((tanh(x)+log(1+x)))");
  }
}
