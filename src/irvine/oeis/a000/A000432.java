package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000432 Series-parallel numbers.
 * @author Sean A. Irvine
 */
public class A000432 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000432() {
    super(3, "4*x^3*(1+x*A000084(x))*(2+x*A000084(x))/(1-x*A000084(x))^5");
  }
}
