package irvine.oeis.a058;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A058816 Denominators in expansion of exp(exp(x)-1)/(2-x).
 * @author Sean A. Irvine
 */
public class A058816 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A058816() {
    super(0, new A058815().s());
  }
}
