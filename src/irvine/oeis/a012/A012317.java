package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012317 Expansion of e.g.f. arcsin(arcsin(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012317 extends EgfSequence {

  /** Construct the sequence. */
  public A012317() {
    super(0, "asin((asin(x)*exp(x)))");
  }
}
