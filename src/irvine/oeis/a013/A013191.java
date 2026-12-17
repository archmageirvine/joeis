package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013191 Expansion of e.g.f. log(cosh(x) + tanh(x)).
 * @author Sean A. Irvine
 */
public class A013191 extends EgfSequence {

  /** Construct the sequence. */
  public A013191() {
    super(0, "log((cosh(x)+tanh(x)))");
  }
}
