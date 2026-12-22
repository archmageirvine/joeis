package irvine.oeis.a270;

import irvine.oeis.SelfDescribingRunSequence;

/**
 * A270641 The sequence a of 1's and 2's starting with (1,1,1,1) such that a(n) is the length of the (n+1)st run of a.
 * @author Gregory Morse
 */
public class A270641 extends SelfDescribingRunSequence {

  /** Construct the sequence. */
  public A270641() {
    super(1, 1, 1, 1);
  }
}
