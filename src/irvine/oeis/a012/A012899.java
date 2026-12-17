package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012899 E.g.f.: exp(arcsin(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A012899 extends EgfSequence {

  /** Construct the sequence. */
  public A012899() {
    super(0, "exp((asin(x)+log(1+x)))");
  }
}
