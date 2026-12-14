package irvine.oeis.a402;

import irvine.oeis.gf.GfSequence;

/**
 * A402344 allocated for Roberto Stenio A. C. de Albuquerque.
 * @author Sean A. Irvine
 */
public class A402344 extends GfSequence {

  /** Construct the sequence. */
  public A402344() {
    super(1, "x*(1 + 5*x + 11*x^2 + 3*x^3) / ((1 - x)^3 * (1 + x)^2)");
  }
}

