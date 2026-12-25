package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378304 Unique sequence s starting with 1,1,2,2 such that if r(r(r(s))) = s and r(s) != s and r(r(s)) != s, where r(#) denotes the runlength sequence of a sequence #.
 * @author Gregory Morse
 */
public class A378304 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378304() {
    super(Output.LIMIT, 0, 1, 2, 2);
  }
}
