package irvine.oeis.a356;

import irvine.oeis.HeinzWords;

/**
 * A356224 Number of divisors of n whose prime indices cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A356224 extends HeinzWords {

  /** Construct the sequence. */
  public A356224() {
    super(p -> A356069.count(p, true));
  }
}
