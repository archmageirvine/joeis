package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012471 Expansion of e.g.f. arctanh(cos(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012471 extends EgfSequence {

  /** Construct the sequence. */
  public A012471() {
    super(0, "atanh((cos(x)*log(1+x)))");
  }
}
