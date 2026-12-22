package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270643 The sequence a of 1's and 2's starting with (1,2,2,1) such that a(n) is the length of the (n+3)rd run of a.
 * @author Gregory Morse
 */
public class A270643 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270643() {
    super(1, 2, 2, 1);
  }
}
