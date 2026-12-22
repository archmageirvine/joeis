package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270645 The sequence a of 1's and 2's starting with (2,1,1,1) such that a(n) is the length of the (n+2)nd run of a.
 * @author Gregory Morse
 */
public class A270645 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270645() {
    super(2, 1, 1, 1);
  }
}
