package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012309 Expansion of e.g.f. sinh(arcsin(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012309 extends EgfSequence {

  /** Construct the sequence. */
  public A012309() {
    super(0, "sinh((asin(x)*log(1+x)))");
  }
}
