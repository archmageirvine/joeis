package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012711 Expansion of e.g.f. arcsin(arctanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012711 extends EgfSequence {

  /** Construct the sequence. */
  public A012711() {
    super(0, "asin((atanh(x)*exp(x)))");
  }
}
