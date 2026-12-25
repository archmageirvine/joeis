package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378305 Unique sequence s starting with 2,1,2 such that if r(r(r(s))) = s and r(s) != s and r(r(s)) != s, where r(#) denotes the runlength sequence of a sequence #.
 * @author Gregory Morse
 */
public class A378305 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378305() {
    super(Output.LIMIT, 1, 1, 2, 2);
  }
}
