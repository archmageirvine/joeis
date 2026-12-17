package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367890 Expansion of e.g.f. exp(3*(exp(x) - 1 - x)).
 * @author Georg Fischer
 */
public class A367890 extends EgfSequence {

  /** Construct the sequence. */
  public A367890() {
    super(0, "exp(((3*x^0)*((exp(x)-1)-x)))");
  }
}
