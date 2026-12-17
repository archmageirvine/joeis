package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308352 Number of k-ary quasitrivial semigroups that have no neutral element on an n-element set.
 *
 * E.g.f.: (1 - x)/(x + 3 - 2*exp(x))
 * @author Georg Fischer
 */
public class A308352 extends EgfSequence {

  /** Construct the sequence. */
  public A308352() {
    super(1, "(1-x)/((x+3)-(2*exp(x)))");
  }
}
