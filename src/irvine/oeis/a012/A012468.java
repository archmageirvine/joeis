package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012468 Expansion of e.g.f. arcsin(cos(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012468 extends EgfSequence {

  /** Construct the sequence. */
  public A012468() {
    super(0, "asin((cos(x)*log(1+x)))");
  }
}
