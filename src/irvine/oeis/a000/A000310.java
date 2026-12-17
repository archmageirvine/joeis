package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000310 Coefficients of iterated exponentials.
 * @author Sean A. Irvine
 */
public class A000310 extends EgfSequence {

  /** Construct the sequence. */
  public A000310() {
    super(1, "-log(1+log(1+log(1+log(1-x))))");
  }
}
