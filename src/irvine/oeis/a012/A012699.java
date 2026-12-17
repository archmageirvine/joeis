package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012699 Expansion of e.g.f. arcsin(arctanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012699 extends EgfSequence {

  /** Construct the sequence. */
  public A012699() {
    super(0, "asin((atanh(x)*log(1+x)))");
  }
}
