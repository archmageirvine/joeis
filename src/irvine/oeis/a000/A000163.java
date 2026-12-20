package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000163 Series-parallel numbers.
 * @author Sean A. Irvine
 */
public class A000163 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000163() {
    super(2, "2*x^2*(1+x*A000084(x))/(1-x*A000084(x))^3");
  }
}
