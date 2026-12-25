package irvine.oeis.a363;

import irvine.oeis.HeinzWords;

/**
 * A363625 Reverse-weighted alternating sum of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A363625 extends HeinzWords {

  /** Construct the sequence. */
  public A363625() {
    super(p -> A363624.weighted(p, true));
  }
}
