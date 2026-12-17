package irvine.oeis.a249;

import irvine.oeis.gf.EgfSequence;

/**
 * A249939 Expansion of e.g.f. 1/(5 - 4*cosh(x)).
 * @author Georg Fischer
 */
public class A249939 extends EgfSequence {

  /** Construct the sequence. */
  public A249939() {
    super(0, 2, "1/(5-4*cosh(x))");
  }
}
