package irvine.oeis.a109;

import irvine.oeis.gf.EgfSequence;

/**
 * A109747 E.g.f.: exp(-exp(-x)+1+x).
 *
 * E.g.f.: exp(-exp(-x)+1+x)
 * @author Georg Fischer
 */
public class A109747 extends EgfSequence {

  /** Construct the sequence. */
  public A109747() {
    super(0, "exp((((-exp((-x)))+1)+x))");
  }
}
