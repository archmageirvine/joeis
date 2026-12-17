package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012403 E.g.f. tanh(arctan(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012403 extends EgfSequence {

  /** Construct the sequence. */
  public A012403() {
    super(2, "tanh((atan(x)*log(1+x)))");
  }
}
