package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368449 Expansion of e.g.f. exp(x) / (1 + log(1 - 2*x)/2).
 * @author Georg Fischer
 */
public class A368449 extends EgfSequence {

  /** Construct the sequence. */
  public A368449() {
    super(0, "exp(x)/(1+(log((1-(2*x)))/(2*x^0)))");
  }
}
