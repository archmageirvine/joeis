package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012315 Expansion of e.g.f. sech(arcsin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012315 extends EgfSequence {

  /** Construct the sequence. */
  public A012315() {
    super(0, "sech((asin(x)*log(1+x)))");
  }
}
