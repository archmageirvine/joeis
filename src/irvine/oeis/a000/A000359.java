package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000359 Coefficients of iterated exponentials.
 * @author Sean A. Irvine
 */
public class A000359 extends EgfSequence {

  /** Construct the sequence. */
  public A000359() {
    super(1, "-log(1+log(1+log(1+log(1+log(1-x)))))");
  }
}
