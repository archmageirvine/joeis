package irvine.oeis.a325;

import irvine.oeis.HeinzWords;

/**
 * A325390 Heinz number of the negated differences plus one of the integer partition with Heinz number n (with the last part taken to be 0).
 * @author Gregory Morse
 */
public class A325390 extends HeinzWords {

  /** Construct the sequence. */
  public A325390() {
    super(p -> A325351.encode(p, true));
  }
}
