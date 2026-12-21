package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270648 The sequence a of 1's and 2's starting with (2,2,2,2) such that a(n) is the length of the (n+1)st run of a.
 * @author Gregory Morse
 */
public class A270648 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270648() {
    super(2, 2, 2, 2);
  }
}
