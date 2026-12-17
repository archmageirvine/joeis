package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013021 Expansion of e.g.f. arctanh(sinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013021 extends EgfSequence {

  /** Construct the sequence. */
  public A013021() {
    super(0, "atanh((sinh(x)+log(1+x)))");
  }
}
