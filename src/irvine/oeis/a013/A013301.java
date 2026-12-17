package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013301 E.g.f.: arctanh(arctanh(x)-log(x+1)).
 * @author Sean A. Irvine
 */
public class A013301 extends EgfSequence {

  /** Construct the sequence. */
  public A013301() {
    super(0, 2, "atanh((atanh(x)-log(1+x)))");
  }
}
