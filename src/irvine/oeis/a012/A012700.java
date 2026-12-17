package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012700 Expansion of e.g.f. tan(arctanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012700 extends EgfSequence {

  /** Construct the sequence. */
  public A012700() {
    super(0, "tan((atanh(x)*log(1+x)))");
  }
}
