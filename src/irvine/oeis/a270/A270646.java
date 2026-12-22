package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270646 The sequence a of 1's and 2's starting with (2,2,1,1) such that a(n) is the length of the (n+2)nd run of a.
 * @author Gregory Morse
 */
public class A270646 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270646() {
    super(2, 2, 1, 1);
  }
}
