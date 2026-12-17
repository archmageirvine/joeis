package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346629 Number of n-digit positive integers that are the product of two integers ending with 2.
 * @author Georg Fischer
 */
public class A346629 extends EgfSequence {

  /** Construct the sequence. */
  public A346629() {
    super(1, "(9*exp(10*x)-9+110*x-50*x^2)/200");
  }
}
