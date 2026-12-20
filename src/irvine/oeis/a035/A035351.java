package irvine.oeis.a035;

import irvine.oeis.gf.EgfSequence;

/**
 * A035351 Number of labeled rooted polygonal cacti with bridges (mixed Husimi trees) with n nodes.
 * @author Sean A. Irvine
 */
public class A035351 extends EgfSequence {

  /** Construct the sequence. */
  public A035351() {
    super(1, "reversion(x*exp(-(2*x-x^2)/(2*(1-x))))");
  }
}
