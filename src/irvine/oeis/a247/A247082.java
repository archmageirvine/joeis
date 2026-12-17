package irvine.oeis.a247;

import irvine.oeis.gf.EgfSequence;

/**
 * A247082 Expansion of e.g.f. (8 - 7*cosh(x)) / (13 - 12*cosh(x)).
 * @author Georg Fischer
 */
public class A247082 extends EgfSequence {

  /** Construct the sequence. */
  public A247082() {
    super(0, 2, "(8-7*cosh(x))/(13-12*cosh(x))");
  }
}
