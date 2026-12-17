package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368450 Expansion of e.g.f. exp(x) / (1 + log(1 - 3*x)/3).
 * @author Georg Fischer
 */
public class A368450 extends EgfSequence {

  /** Construct the sequence. */
  public A368450() {
    super(0, "exp(x)/(1+(log((1-(3*x)))/(3*x^0)))");
  }
}
