package irvine.oeis.a402;

import irvine.oeis.gf.GfSequence;

/**
 * A402344 Numbers k such that 10*k+6 or 10*k+4 is the square of a number ending in 4 or 8, respectively.
 * @author Sean A. Irvine
 */
public class A402344 extends GfSequence {

  /** Construct the sequence. */
  public A402344() {
    super(1, "x*(1 + 5*x + 11*x^2 + 3*x^3) / ((1 - x)^3 * (1 + x)^2)");
  }
}

