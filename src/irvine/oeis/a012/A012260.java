package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012260 Expansion of e.g.f. exp(arctanh(arctan(x))).
 * @author Sean A. Irvine
 */
public class A012260 extends EgfSequence {

  /** Construct the sequence. */
  public A012260() {
    super(0, "exp(atanh(atan(x)))");
  }
}
