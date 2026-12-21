package irvine.oeis.a367;

import irvine.oeis.InverseSequence;

/**
 * A367584 Least number whose multiset multiplicity kernel (in which each prime exponent becomes the least prime factor with that exponent) is n. First position of n in A367580.
 * @author Gregory Morse
 */
public class A367584 extends InverseSequence {

  /** Construct the sequence. */
  public A367584() {
    super(1, new A367580());
  }
}
