package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308354 Number of (2k+1)-ary quasitrivial semigroups that have two neutral elements on an n-element set.
 *
 * E.g.f.: x^2/(3 - 2*exp(x) + x)/2
 * @author Georg Fischer
 */
public class A308354 extends EgfSequence {

  /** Construct the sequence. */
  public A308354() {
    super(1, "((x^2)/((3-(2*exp(x)))+x))/2");
  }
}
