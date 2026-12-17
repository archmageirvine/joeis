package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013263 Expansion of e.g.f. sinh(log(x+1) - sinh(x)).
 * @author Sean A. Irvine
 */
public class A013263 extends EgfSequence {

  /** Construct the sequence. */
  public A013263() {
    super(0, "sinh((log(1+x)-sinh(x)))");
  }
}
