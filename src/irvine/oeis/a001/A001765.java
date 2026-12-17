package irvine.oeis.a001;

import irvine.oeis.gf.EgfSequence;

/**
 * A001765 Coefficients of iterated exponentials.
 * @author Sean A. Irvine
 */
public class A001765 extends EgfSequence {

  /** Construct the sequence. */
  public A001765() {
    super(1, "-log(1+log(1+log(1+log(1+log(1+log(1+log(1-x)))))))");
  }
}
