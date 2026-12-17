package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308362 Number of (2k+1)-ary quasitrivial semigroups on an n-element set.
 * @author Georg Fischer
 */
public class A308362 extends EgfSequence {

  /** Construct the sequence. */
  public A308362() {
    super(1, "(2+x^2)/(6-4*exp(x)+2*x)");
  }
}
