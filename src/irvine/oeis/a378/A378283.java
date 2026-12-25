package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378283 Unique sequence s starting with 1,1,2,1 such that if r(r(r(s) = s and r(s) != s and r(r(s) != s, where r(#) denotes the runlength sequence of a sequence #.
 * @author Gregory Morse
 */
public class A378283 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378283() {
    super(Output.LIMIT, 0, 1, 1, 2);
  }
}
