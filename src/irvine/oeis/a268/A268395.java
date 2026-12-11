package irvine.oeis.a268;

import irvine.oeis.PartialSumSequence;

/**
 * A268395 Partial sums of A268389.
 * @author Gregory Morse
 */
public class A268395 extends PartialSumSequence {

  /** Construct the sequence. */
  public A268395() {
    super(0, new A268389().prepend(0));
  }
}
