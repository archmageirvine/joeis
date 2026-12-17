package irvine.oeis.a297;

import irvine.oeis.gf.EgfSequence;

/**
 * A297213 Expansion of e.g.f. log(1 + arctanh(x))*exp(-x).
 *
 * E.g.f.: log(1 + arctanh(x))*exp(-x)
 * @author Georg Fischer
 */
public class A297213 extends EgfSequence {

  /** Construct the sequence. */
  public A297213() {
    super(0, "log((1+atanh(x)))*exp((-x))");
  }
}
