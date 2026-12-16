package irvine.oeis.a268;

import irvine.oeis.PartialSumSequence;

/**
 * A268678 Distinct values in A268395; partial sums of A268679.
 * @author Gregory Morse
 */
public class A268678 extends PartialSumSequence {

  /** Construct the sequence. */
  public A268678() {
    super(0, new A268679().prepend(0));
  }
}
