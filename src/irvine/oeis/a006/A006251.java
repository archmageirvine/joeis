package irvine.oeis.a006;

import irvine.oeis.gf.GfSequence;

/**
 * A006251 Number of n-element posets which are unions of 2 chains.
 * @author Sean A. Irvine
 */
public class A006251 extends GfSequence {

  /** Construct the sequence. */
  public A006251() {
    super(0, "4/(2-2*x+sqrt(1-4*x)+sqrt(1-4*x^2))");
  }
}
