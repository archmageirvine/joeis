package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013341 E.g.f.: exp(sin(x)-log(x+1)).
 * @author Sean A. Irvine
 */
public class A013341 extends EgfSequence {

  /** Construct the sequence. */
  public A013341() {
    super(0, "exp((sin(x)-log(1+x)))");
  }
}
