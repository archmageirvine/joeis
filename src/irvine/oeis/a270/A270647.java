package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270647 The sequence a of 1's and 2's starting with (2,2,1,2) such that a(n) is the length of the (n+3)rd run of a.
 * @author Gregory Morse
 */
public class A270647 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270647() {
    super(2, 2, 1, 2);
  }
}
