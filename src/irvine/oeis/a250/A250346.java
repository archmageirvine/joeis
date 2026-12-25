package irvine.oeis.a250;

import irvine.oeis.gf.GfSequence;

/**
 * A250346 Number of length n arrays x(i), i=1..n with x(i) in i..i+3 and no value appearing more than 2 times.
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A250346 extends GfSequence {

  /** Construct the sequence. */
  public A250346() {
    super(0, "1 / (1 - 4*x + 2*x^3 + 5*x^4 - x^6)");
  }
}
