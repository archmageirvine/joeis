package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003723 E.g.f. exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A003723 extends EgfSequence {

  /** Construct the sequence. */
  public A003723() {
    super(0, "exp(tanh(x))");
  }
}
