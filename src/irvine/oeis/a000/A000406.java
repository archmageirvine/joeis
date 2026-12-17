package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000406 Coefficients of iterated exponentials.
 * @author Sean A. Irvine
 */
public class A000406 extends EgfSequence {

  /** Construct the sequence. */
  public A000406() {
    super(1, "-log(1+log(1+log(1+log(1+log(1+log(1-x))))))");
  }
}
