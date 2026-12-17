package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365299 Expansion of e.g.f. exp(x+exp(x)-1)/(2-exp(x)).
 * @author Georg Fischer
 */
public class A365299 extends EgfSequence {

  /** Construct the sequence. */
  public A365299() {
    super(0, "exp(((x+exp(x))-1))/((2*x^0)-exp(x))");
  }
}
