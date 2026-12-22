package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270642 The sequence a of 1's and 2's starting with (1,1,2,2) such that a(n) is the length of the (n+2)nd run of a.
 * @author Gregory Morse
 */
public class A270642 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270642() {
    super(1, 1, 2, 2);
  }
}
