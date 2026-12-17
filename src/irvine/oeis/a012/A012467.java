package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012467 Expansion of e.g.f. sech(arctan(x)^2), even powers only.
 * @author Sean A. Irvine
 */
public class A012467 extends EgfSequence {

  /** Construct the sequence. */
  public A012467() {
    super(0, 2, "sech((atan(x)^2))");
  }
}
