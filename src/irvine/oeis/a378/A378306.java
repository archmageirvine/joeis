package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378306 Unique sequence s starting with 2,2 such that if r(r(r(s))) = s and r(s) != s and r(r(s)) != s, where r(#) denotes the runlength sequence of a sequence #.
 * @author Gregory Morse
 */
public class A378306 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378306() {
    super(Output.LIMIT, 2, 1, 2, 2);
  }
}
